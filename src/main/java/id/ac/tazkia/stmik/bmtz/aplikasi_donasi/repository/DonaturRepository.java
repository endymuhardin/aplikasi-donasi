package id.ac.tazkia.stmik.bmtz.aplikasi_donasi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import id.ac.tazkia.stmik.bmtz.aplikasi_donasi.entity.Donatur;

public interface DonaturRepository extends JpaRepository<Donatur, UUID> {
    
}
