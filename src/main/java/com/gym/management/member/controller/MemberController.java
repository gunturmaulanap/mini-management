package com.gym.management.member.controller;

// Mengimpor class internal domain member untuk diolah datanya
import com.gym.management.member.domain.Member;
import com.gym.management.member.service.MemberService;
// Mengimpor anotasi REST Web untuk mengurus pemetaan URL internet HTTP REST API
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController                  // Line 1: Menandakan bahwa setiap return value fungsi di class ini otomatis diubah menjadi format JSON
@RequestMapping("/api/members")    // Line 2: Menetapkan base URL utama untuk mengakses fitur-fitur member di internet
public class MemberController {

    private final MemberService memberService;

    @Autowired                   // Line 3: Melakukan Dependency Injection untuk menarik objek MemberService
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping                 // Line 4: Memetakan HTTP POST Request (biasanya dari aplikasi Frontend untuk tombol 'Simpan')
    public Member createMember(@RequestBody Member member) {
        // @RequestBody berfungsi menyedot teks JSON kiriman frontend dan merakitnya menjadi objek Java Member
        return memberService.daftarMember(member);
    }

    @GetMapping                  // Line 5: Memetakan HTTP GET Request untuk mengambil seluruh data dari endpoint URL
    public List<Member> getAllMembers() {
        return memberService.ambilSemuaMember();
    }
}