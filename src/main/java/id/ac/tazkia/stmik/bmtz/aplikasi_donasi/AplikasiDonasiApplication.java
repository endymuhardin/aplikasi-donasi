package id.ac.tazkia.stmik.bmtz.aplikasi_donasi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode;

@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode=PageSerializationMode.VIA_DTO)
public class AplikasiDonasiApplication {

	public static void main(String[] args) {
		SpringApplication.run(AplikasiDonasiApplication.class, args);
	}

}
