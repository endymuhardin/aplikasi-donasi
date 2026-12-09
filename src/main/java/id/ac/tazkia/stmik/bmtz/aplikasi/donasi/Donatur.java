package id.ac.tazkia.stmik.bmtz.aplikasi.donasi;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity 
@Table(name = "donatur")
@Data 
public class Donatur {

    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @NotNull @NotEmpty @Size (min = 3, max = 50)
    private String username;

    @NotNull @NotEmpty
    private String fullname;
    
    private String address;

    @Email 
    private String email;
    private String mobilePhone;
    
}
