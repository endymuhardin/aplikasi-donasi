package id.ac.tazkia.stmik.bmtz.aplikasi.donasi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Controller 
@Slf4j 
public class DonaturController {
    @Autowired private DonaturRepository donaturRepository;

    @GetMapping("/donasi/donatur/list")
    public void tampilkanDataDonatur(Pageable page, Model data){
        log.debug("Menjalankan method tampilkan data donatur di class DonaturController");

        Page<Donatur> dataDonatur = donaturRepository.findAll(page);
        data.addAttribute("donatur", dataDonatur);
    }

    @GetMapping ("/donasi/donatur/form")
    public void tampilkanFormInputDonatur(){
        
    }

    @PostMapping ("/donasi/donatur/form")
    public String simpanFormInputDonatur(@ModelAttribute @Valid Donatur d, BindingResult errors){
        log.debug("Menjalankan method simpanFormInputDonatur");
        log.debug("Username : {}", d.getUsername());

        log.debug("Ada error validasi : {}", errors.hasErrors());
        log.debug("Jumlah error validasi : {}", errors.getFieldErrorCount());
        if(errors.hasErrors()){
            for(FieldError e : errors.getFieldErrors()){
                log.debug("Field : {}, Error : {}", 
                e.getField() , e.getDefaultMessage());
            }

            return "/donasi/donatur/form";
        }

        log.debug("Tidak ada validasi error");
        donaturRepository.save(d);
        return "redirect:list";
    }
}
