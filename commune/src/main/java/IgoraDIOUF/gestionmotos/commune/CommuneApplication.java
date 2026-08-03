package IgoraDIOUF.gestionmotos.commune;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"Controlleur", "IgoraDIOUF.gestionmotos.commune"})
public class CommuneApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommuneApplication.class, args);
	}

}
