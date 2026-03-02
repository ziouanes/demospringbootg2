package org.o7planning.demospringbootg2;

import org.o7planning.demospringbootg2.entities.Client;
import org.o7planning.demospringbootg2.entities.Compte;
import org.o7planning.demospringbootg2.entities.Operation;
import org.o7planning.demospringbootg2.repositories.ClientRepository;
import org.o7planning.demospringbootg2.repositories.CompteRepository;
import org.o7planning.demospringbootg2.repositories.OperationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.FixedLocaleResolver;

import java.util.Date;
import java.util.Locale;

@SpringBootApplication
public class Demospringbootg2Application {

    public static void main(String[] args) {
        SpringApplication.run(Demospringbootg2Application.class, args);
    }

    @Bean
    CommandLineRunner start(ClientRepository clientRepository,
                            CompteRepository compteRepository,
                            OperationRepository operationRepository) {
        return args -> {
//            Client c1 = clientRepository.save(new Client("Hassan", "El Houmi", "Casa", "0661234567"));
//            Client c2 = clientRepository.save(new Client("Jamal", "Rafik", "Rabat", "0661234568"));
//
//            Compte cp1 = compteRepository.save(new Compte("CP1", new Date(), 90000, c1));
//            Compte cp2 = compteRepository.save(new Compte("CP2", new Date(), 6000, c1));
//            Compte cp3 = compteRepository.save(new Compte("CP3", new Date(), 5500, c2));
//
//            operationRepository.save(new Operation(null, new Date(), "VERSEMENT", 8000, cp1));
//            operationRepository.save(new Operation(null, new Date(), "RETRAIT", 4000, cp1));
//            operationRepository.save(new Operation(null, new Date(), "VERSEMENT", 2300, cp2));
//            operationRepository.save(new Operation(null, new Date(), "RETRAIT", 4500, cp2));
        };
    }

    @Bean
    public LocaleResolver localeResolver() {
        return new FixedLocaleResolver(Locale.forLanguageTag("fr-FR"));
    }
}
