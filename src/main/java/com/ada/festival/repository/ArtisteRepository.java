package com.ada.festival.repository;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ada.festival.model.Artiste;

public interface ArtisteRepository extends JpaRepository<Artiste, Integer> {
    public List<Artiste> findByNomContainingIgnoreCase(String text);
    public List<Artiste> findByJourIgnoreCase(String text);
    @EntityGraph(attributePaths = {"genre"})
    public List<Artiste> findBySceneId(int sceneId);
    public List<Artiste> findByGenreId(int genreId);
    public Artiste findOneByNomContainingIgnoreCase(String text);
    @Override
    @EntityGraph(attributePaths = {"genre", "scene"})
    List<Artiste> findAll();
}
