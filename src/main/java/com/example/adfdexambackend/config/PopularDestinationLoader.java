package com.example.adfdexambackend.config;

import com.example.adfdexambackend.entity.Destination;
import com.example.adfdexambackend.repository.DestinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class PopularDestinationLoader {

    @Autowired
    private DestinationRepository destinationRepository;

    @Bean
    public CommandLineRunner loadDestinationData() {
        return args -> {
            // Only load data if database is empty
            if (destinationRepository.count() == 0) {
                List<Destination> destinations = Arrays.asList(
                        new Destination(
                                "Hoi An",
                                4.8f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                true),
                        new Destination(
                                "Ha Long Bay",
                                4.9f,
                                "https://images.unsplash.com/photo-1528127269322-539801943592",
                                false),
                        new Destination(
                                "Sapa",
                                4.6f,
                                "https://images.unsplash.com/photo-1583417269056-8a8d8c2c1b3e",
                                true),
                        new Destination(
                                "Da Nang",
                                4.7f,
                                "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b",
                                false),
                        new Destination(
                                "Nha Trang",
                                4.5f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                true),
                        new Destination(
                                "Phu Quoc",
                                4.7f,
                                "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b",
                                false),
                        new Destination(
                                "Dalat",
                                4.6f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                true),
                        new Destination(
                                "Hue",
                                4.5f,
                                "https://images.unsplash.com/photo-1528127269322-539801943592",
                                false),
                        new Destination(
                                "Mui Ne",
                                4.4f,
                                "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b",
                                true),
                        new Destination(
                                "Ninh Binh",
                                4.8f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                false),
                        new Destination(
                                "Con Dao",
                                4.7f,
                                "https://images.unsplash.com/photo-1528127269322-539801943592",
                                true),
                        new Destination(
                                "Hanoi",
                                4.6f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                false),
                        new Destination(
                                "Ho Chi Minh City",
                                4.5f,
                                "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b",
                                true),
                        new Destination(
                                "Phong Nha",
                                4.9f,
                                "https://images.unsplash.com/photo-1528127269322-539801943592",
                                false),
                        new Destination(
                                "Cat Ba Island",
                                4.6f,
                                "https://images.unsplash.com/photo-1583417319070-4a69db38a482",
                                true));

                destinationRepository.saveAll(destinations);
                System.out.println("✅ Loaded " + destinations.size() + " popular destinations into database");
            } else {
                System.out.println("ℹ️ Destination data already exists. Skipping data load.");
            }
        };
    }
}
