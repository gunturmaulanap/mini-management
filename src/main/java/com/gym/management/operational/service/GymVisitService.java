package com.gym.management.operational.service;

// Mengimpor entitas dan repositori dari kedua domain (Member & Operational) sebagai implementasi DDD
import com.gym.management.member.domain.Member;
import com.gym.management.member.repository.MemberRepository;
import com.gym.management.operational.domain.GymVisit;
import com.gym.management.operational.repository.GymVisitRepository;
// Mengimpor anotasi penunjang arsitektur Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service // Line 1: Menandakan sebagai pusat logika operasional harian gym
public class GymVisitService {

    private final GymVisitRepository gymVisitRepository;
    private final MemberRepository memberRepository; // Memanggil repositori domain lain untuk validasi lintas-domain

    @Autowired // Line 2: Melakukan Dependency Injection untuk menyuntikkan kedua repositori sekaligus
    public GymVisitService(GymVisitRepository gymVisitRepository, MemberRepository memberRepository) {
        this.gymVisitRepository = gymVisitRepository;
        this.memberRepository = memberRepository;
    }

    // PUSAT ATURAN BISNIS OPERASIONAL: Proses Check-In dan Kalkulasi Biaya Kasir Otomatis
    public GymVisit lakukanCheckIn(String idMember) {
        // 1. Ambil kotak kado arsip member dari database MySQL menggunakan id-nya
        Optional<Member> memberOptional = memberRepository.findById(idMember);

        // 2. LOGIKA IS_PRESENT: Kita goyang kado-nya. Jika isinya TIDAK ADA (false), lempar error!
        if (!memberOptional.isPresent()) {
            throw new RuntimeException("Gagal Check-In! ID Member tidak terdaftar di sistem.");
        }

        // 3. LOGIKA GET: Jika lolos sensor di atas, kita aman membuka kado untuk mengambil data aslinya
        Member memberAsli = memberOptional.get();

        // 4. Proses kalkulasi aturan bisnis keuangan gym
        GymVisit kunjunganBaru = new GymVisit();
        kunjunganBaru.setIdMember(idMember);
        kunjunganBaru.setWaktuHadir(LocalDateTime.now()); // Mengisi waktu saat ini secara otomatis

        // Menerapkan logika teks EqualsIgnoreCase yang kita pelajari kemarin untuk menentukan tarif kasir
        if (memberAsli.getTipePaket().equalsIgnoreCase("VIP")) {
            kunjunganBaru.setBiayaKasir(0);        // Member VIP gratis latihan sepuasnya!
        } else {
            kunjunganBaru.setBiayaKasir(50000);    // Member Reguler wajib bayar Rp 50.000 setiap datang
        }

        // 5. Simpan catatan kunjungan operasional ini ke tabel MySQL 'gym_visits'
        return gymVisitRepository.save(kunjunganBaru);
    }
}