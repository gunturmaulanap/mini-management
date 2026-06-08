package com.gym.management.member.domain;

// Mengimpor anotasi JPA untuk menandai bahwa class ini adalah perwujudan tabel database
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// Mengimpor generator kode otomatis milik Lombok
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                                 // Line 1: Menandakan class ini wajib diubah menjadi tabel database oleh JPA
@Table(name = "members")                // Line 2: Menentukan nama tabel fisik di MySQL bernama 'members'
@Data                                   // Line 3: Menyuruh Lombok membuat Getter, Setter, equals, dan toString otomatis
@NoArgsConstructor                      // Line 4: Membuat constructor kosong tanpa argumen (wajib untuk operasi internal JPA)
@AllArgsConstructor                     // Line 5: Membuat constructor lengkap dengan semua parameter field
public class Member {

    @Id                                 // Line 6: Menandai field di bawahnya sebagai Primary Key (kunci unik utama) di MySQL
    private String idMember;

    private String nama;
    private String tipePaket;           // Isinya berupa String: "Reguler" atau "VIP"
}