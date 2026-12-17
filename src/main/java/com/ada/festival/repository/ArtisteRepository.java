package com.ada.festival.repository;

// import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ada.festival.model.Artiste;

public interface ArtisteRepository extends JpaRepository<Artiste, Integer> {}
