package com.gym.management.member.service;

// Mengimpor class domain dan repositori internal dari domain member
import com.gym.management.member.domain.Member;
import com.gym.management.member.repository.MemberRepository;
// Mengimpor anotasi pendukung Dependency Injection dan Logika Bisnis Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// Mengimpor utilitas Java bawaan untuk struktur data List dan pelindung data Null (Optional)
import java.util.List;
import java.util.Optional;

@Service // Line 1: Mendaftarkan class ini sebagai komponen logis (Service Layer) di dalam Application Context Spring
public class MemberService {

    // Mengunci objek repository agar tidak bisa diubah secara tidak sengaja setelah di-inject
    private final MemberRepository memberRepository;

    @Autowired // Line 2: Menyuruh Spring otomatis mencarikan dan memasang komponen MemberRepository ke dalam constructor ini
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Alur CRUD - CREATE: Menyimpan profil baru ke MySQL
    public Member daftarMember(Member member) {
        return memberRepository.save(member); // .save() otomatis melakukan kueri 'INSERT INTO members ...' di MySQL
    }

    // Alur CRUD - READ ALL: Mengambil seluruh baris data dari MySQL
    public List<Member> ambilSemuaMember() {
        return memberRepository.findAll(); // .findAll() otomatis melakukan kueri 'SELECT * FROM members'
    }

    // Alur CRUD - READ SINGLE: Mengambil satu baris data memakai konsep kotak kado Optional
    public Optional<Member> ambilMemberById(String id) {
        return memberRepository.findById(id); // .findById() otomatis melakukan kueri 'SELECT * FROM members WHERE id = ...'
    }
}