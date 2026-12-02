package id.ac.tazkia.stmik.bmtz.aplikasi_donasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import id.ac.tazkia.stmik.bmtz.aplikasi_donasi.entity.Donatur;
import id.ac.tazkia.stmik.bmtz.aplikasi_donasi.repository.DonaturRepository;

@RestController 
public class DonaturApiController {

    @Autowired private DonaturRepository donaturRepository;

    @GetMapping ("/api/donatur/")
    public Page<Donatur> daftarDonatur(Pageable page){
        return donaturRepository.findAll(page);
    }
}
