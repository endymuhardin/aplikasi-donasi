package id.ac.tazkia.stmik.bmtz.aplikasi_donasi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import id.ac.tazkia.stmik.bmtz.aplikasi_donasi.entity.Donatur;
import id.ac.tazkia.stmik.bmtz.aplikasi_donasi.repository.DonaturRepository;
import lombok.extern.slf4j.Slf4j;

@Controller 
@Slf4j 
public class DonaturController {
    @Autowired private DonaturRepository donaturRepository;

    @GetMapping("/donatur/list")
    public void tampilkanDataDonatur(Pageable page, Model data){
        log.debug("Menjalankan method tampilkan data donatur di class DonaturController");

        Page<Donatur> dataDonatur = donaturRepository.findAll(page);
        data.addAttribute("donatur", dataDonatur);
    }

    @GetMapping ("/donatur/form")
    public void tampilkanFormInputDonatur(){
        
    }
}
