package com.ada.festival;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ada.festival.repository.ArtisteRepository;

import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class FestivalApplication implements CommandLineRunner {
	private final ArtisteRepository artisteRepository;

 	public FestivalApplication(ArtisteRepository artisteRepository) {
        this.artisteRepository = artisteRepository;
    }

	public static void main(String[] args) {
		SpringApplication.run(FestivalApplication.class, args);
	}

	@Override
    public void run(String... args) {
        System.out.println("=== Festival ===");
        System.out.println("Nombre d'artistes : " + artisteRepository.count());
    }

}
