package id.ac.tazkia.stmik.bmtz.aplikasi.donasi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class DonaturApiController {

    @Autowired private DonaturRepository donaturRepository;

    @GetMapping ("/api/donatur/")
    public Page<Donatur> daftarDonatur(Pageable page){
        return donaturRepository.findAll(page);
    }
}
