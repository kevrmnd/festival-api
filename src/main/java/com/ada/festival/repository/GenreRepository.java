package com.ada.festival.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import com.ada.festival.model.Genre;

@Repository
public interface GenreRepository extends JpaRepository<Genre,Integer> {
    public List<Genre> findAll();
    public List<Genre> findByNomContainingIgnoreCase(String name);
    public Genre findOneByNomIgnoreCase(String text);
}
