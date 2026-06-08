package com.gym.management.operational;

// Mengimpor objek entity data dari kedua domain bisnis
import com.gym.management.member.domain.Member;
import com.gym.management.member.repository.MemberRepository;
import com.gym.management.operational.domain.GymVisit;
import com.gym.management.operational.service.GymVisitService;
// Mengimpor alat penguji otomatis milik JUnit dan Spring Boot
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
// LINE SAKRAL 1: @SpringBootTest memberi tahu JUnit untuk menyalakan mesin Spring Boot utuh
// dan membaca file 'application.properties' asli kamu, sehingga tes ini langsung MENEMBAK DATABASE MYSQL NYATA!
public class GymVisitServiceTest {

    @Autowired
    private GymVisitService gymVisitService; // Robot penguji meminta komponen otak bisnis operasional

    @Autowired
    private MemberRepository memberRepository; // Robot penguji memerlukan akses langsung untuk menyuntik data testing

    @Test
    public void testCheckInMemberVIP_HarusnyaBiayaKasirNolRupiah_DiMySQL() {
        // =========================================================================
        // 1. GIVEN: Kita sengaja mendaftarkan data testing Member VIP langsung ke MySQL
        // =========================================================================
        Member memberTestVip = new Member("M-TEST-VIP", "Guntur Maulana Test", "VIP");
        memberRepository.save(memberTestVip); // Data tersimpan nyata di tabel MySQL kamu

        // =========================================================================
        // 2. WHEN: Kita memicu fungsi bisnis operasional kasir untuk melakukan check-in
        // =========================================================================
        GymVisit hasilKunjungan = gymVisitService.lakukanCheckIn("M-TEST-VIP");

        // =========================================================================
        // 3. THEN: Pembuktian Mutu Otomatis oleh Satpam Assertions JUnit
        // =========================================================================

        // Pembuktian A: Pastikan ID Member yang terekam di nota kunjungan cocok dengan yang datang
        Assertions.assertEquals("M-TEST-VIP", hasilKunjungan.getIdMember());

        // Pembuktian B: Sesuai aturan bisnis, jika tipenya VIP maka biaya kasir HARUS Rp 0!
        // Jika logikamu bocor atau salah hitung, baris assertions ini akan memicu SILANG MERAH di IntelliJ.
        Assertions.assertEquals(0.0, hasilKunjungan.getBiayaKasir());
    }
}