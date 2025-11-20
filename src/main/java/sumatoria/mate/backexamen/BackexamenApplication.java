package sumatoria.mate.backexamen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Clase principal de la aplicación Spring Boot
 * Configura el escaneo de entidades y repositorios en el paquete sumatoria.backexamen
 */
@SpringBootApplication(scanBasePackages = "sumatoria.backexamen")
@EntityScan(basePackages = "sumatoria.backexamen.entity")
@EnableJpaRepositories(basePackages = "sumatoria.backexamen.repository")
public class BackexamenApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackexamenApplication.class, args);
    }

}
