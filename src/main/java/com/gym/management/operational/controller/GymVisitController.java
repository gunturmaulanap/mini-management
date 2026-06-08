package com.gym.management.operational.controller;

// Mengimpor entitas kunjungan dan kelas service operasional
import com.gym.management.operational.domain.GymVisit;
import com.gym.management.operational.service.GymVisitService;
// Mengimpor anotasi web controller Spring
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController                      // Line 1: Mengatur class agar memuntahkan data dalam format JSON murni
@RequestMapping("/api/operational")   // Line 2: Mengatur endpoint utama untuk divisi operasional kasir gym
public class GymVisitController {

    private final GymVisitService gymVisitService;

    @Autowired                       // Line 3: Dependency Injection untuk memanggil komponen bisnis service
    public GymVisitController(GymVisitService gymVisitService) {
        this.gymVisitService = gymVisitService;
    }

    @PostMapping("/checkin/{idMember}") // Line 4: Memetakan URL internet untuk memicu aksi kasir (misal: /api/operational/checkin/M01)
    public GymVisit checkInMember(@PathVariable String idMember) {
        // @PathVariable bertugas menangkap teks ID Member langsung dari potongan alamat URL internet
        return gymVisitService.lakukanCheckIn(idMember);
    }
}