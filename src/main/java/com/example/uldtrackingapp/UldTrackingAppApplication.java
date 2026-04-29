package com.example.uldtrackingapp;

import com.example.uldtrackingapp.model.Uld;
import com.example.uldtrackingapp.repository.UldRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UldTrackingAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(UldTrackingAppApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(UldRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Uld("ULD001", "AKE", "Loaded", "JFK"));
                repository.save(new Uld("ULD002", "PAG", "In Transit", "LHR"));
                repository.save(new Uld("ULD003", "PMC", "Available", "DXB"));
            }
        };
    }
}
