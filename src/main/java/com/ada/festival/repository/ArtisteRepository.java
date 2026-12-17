package com.ada.festival.repository;

import java.util.List;

// import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ada.festival.model.Artiste;

public interface ArtisteRepository extends JpaRepository<Artiste, Integer> {
    public List<Artiste> findByNom(String text);

    List<Artiste> findByNomContainingIgnoreCase(String text);
}
