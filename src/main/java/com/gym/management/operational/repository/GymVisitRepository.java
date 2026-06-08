package com.gym.management.operational.repository;

// Mengimpor objek entity operasional
import com.gym.management.operational.domain.GymVisit;
// Mengimpor interface sakral penyedia CRUD otomatis milik Spring Data
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Line 1: Mendaftarkan interface ini sebagai gerbang akses data operasional ke MySQL
public interface GymVisitRepository extends JpaRepository<GymVisit, Long> {
    // Line 2: Mewarisi fungsi CRUD dengan target objek <GymVisit> dan tipe data Primary Key berupa <Long>
}