package com.gym.management.member.repository;

// Mengimpor Entity Member sebagai target tipe objek yang diurus oleh repository ini
import com.gym.management.member.domain.Member;

// Mengimpor interface utama Spring Data JPA yang menyediakan ratusan fungsi CRUD otomatis
import org.springframework.data.jpa.repository.JpaRepository;

// Mengimpor penanda komponen repositori data
import org.springframework.stereotype.Repository;

@Repository // Line 1: Memberi tahu Spring Boot bahwa interface ini memegang kendali atas akses data (DAO)
public interface MemberRepository extends JpaRepository<Member, String> {
    // Line 2: Mewarisi (extends) JpaRepository dengan target objek <Member> dan tipe data Primary Key-nya <String>.
    // Kelas ini dibiarkan kosong karena Spring otomatis melahirkan fungsi database di balik layar.
}