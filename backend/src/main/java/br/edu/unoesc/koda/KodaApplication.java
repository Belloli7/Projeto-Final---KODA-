package br.edu.unoesc.koda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Ponto de entrada da API web KODA. */
@SpringBootApplication
public class KodaApplication {
    public static void main(String[] args) {
        SpringApplication.run(KodaApplication.class, args);
    }
}
