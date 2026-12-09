package id.ac.tazkia.stmik.bmtz.aplikasi.donasi;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity 
@Table(name = "donatur")
@Data 
public class Donatur {

    @Id
    private UUID id;

    @NotNull @NotEmpty 
    private String username;
    private String fullname;
    private String address;
    private String email;
    private String mobilePhone;
    
}
