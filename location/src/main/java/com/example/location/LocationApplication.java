package com.example.location;

import com.example.location.model.Location;
import com.example.location.repository.LocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LocationApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocationApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(LocationRepository locationRepository) {
        return args -> {

            if (locationRepository.count() == 0) {

                locationRepository.save(
                        new Location(null, 13.4050, 52.5200, "Berlin")
                );

                locationRepository.save(
                        new Location(null, 2.3522, 48.8566, "Paris")
                );

                locationRepository.save(
                        new Location(null, 45.1749, 54.1838, "Saransk")
                );

                System.out.println(">>> TEST LOCATIONS CREATED");
            }
        };
    }
}
