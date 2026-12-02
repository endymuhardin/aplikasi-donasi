package id.ac.tazkia.stmik.bmtz.aplikasi.donasi;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DonaturRepository extends JpaRepository<Donatur, UUID> {
    
}
