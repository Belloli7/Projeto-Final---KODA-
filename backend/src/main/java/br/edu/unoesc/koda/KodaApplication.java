
package br.edu.unoesc.koda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação KODA.
 *
 * Responsável por iniciar a API web utilizando o Spring Boot.
 */
@SpringBootApplication
public class KodaApplication {

    /**
     * Construtor padrão da classe principal da aplicação KODA.
     */
    public KodaApplication() {
    }

    /**
     * Inicia a aplicação web KODA por meio do Spring Boot.
     *
     * @param args argumentos recebidos na inicialização
     */
    public static void main(String[] args) {
        SpringApplication.run(KodaApplication.class, args);
    }
}
