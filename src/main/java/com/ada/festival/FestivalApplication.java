package com.ada.festival;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ada.festival.repository.ArtisteRepository;

@SpringBootApplication
public class FestivalApplication {
	private final ArtisteRepository artisteRepository;

 	public FestivalApplication(ArtisteRepository artisteRepository) {
        this.artisteRepository = artisteRepository;
    }

	public static void main(String[] args) {
		SpringApplication.run(FestivalApplication.class, args);
	}
}
