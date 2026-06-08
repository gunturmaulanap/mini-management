package com.gym.management.operational.domain;

// Mengimpor komponen pemetaan database JPA
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// Mengimpor pemicu keajaiban kode otomatis milik Lombok
import lombok.Data;
import java.time.LocalDateTime;

@Entity                                 // Line 1: Mendaftarkan class ini sebagai tabel di MySQL
@Table(name = "gym_visits")             // Line 2: Menamai tabel fisiknya menjadi 'gym_visits'
@Data                                   // Line 3: Membuatkan Getter-Setter otomatis lewat Lombok
public class GymVisit {

    @Id                                 // Line 4: Primary Key unik
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Line 5: Menyuruh MySQL otomatis mengisi nomor ID secara berurutan (Auto Increment: 1, 2, 3, dst)
    private Long idKunjungan;

    private String idMember;            // String ID penghubung untuk tahu siapa member yang datang
    private LocalDateTime waktuHadir;   // Mencatat tanggal dan jam kedatangan secara presisi
    private double biayaKasir;          // Nominal biaya yang harus dibayar di meja kasir
}