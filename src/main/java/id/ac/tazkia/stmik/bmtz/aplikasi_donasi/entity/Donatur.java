package id.ac.tazkia.stmik.bmtz.aplikasi_donasi.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Table(name = "donatur")
@Data 
public class Donatur {

    @Id
    private UUID id;
    private String username;
    private String fullname;
    private String address;
    private String email;
    private String mobilePhone;
    
}
