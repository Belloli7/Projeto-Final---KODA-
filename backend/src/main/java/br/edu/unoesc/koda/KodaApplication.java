
package br.edu.unoesc.koda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Inicializa a aplicação KODA em Spring Boot. */
@SpringBootApplication
public class KodaApplication {

    public KodaApplication() {
    }

    public static void main(String[] args) {
        SpringApplication.run(KodaApplication.class, args);
    }
}
