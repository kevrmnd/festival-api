package com.ada.festival.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ada.festival.dto.ArtisteRequest;
import com.ada.festival.model.Artiste;
import com.ada.festival.model.ArtisteDetail;
import com.ada.festival.model.Genre;
import com.ada.festival.model.Scene;
import com.ada.festival.repository.ArtisteRepository;
import com.ada.festival.repository.SceneRepository;
import com.ada.festival.repository.GenreRepository;

@Service
public class ArtisteService {
    private final ArtisteRepository artisteRepository;
    private final SceneRepository sceneRepository;
    private final GenreRepository genreRepository;

    public ArtisteService(ArtisteRepository artisteRepository, SceneRepository sceneRepository, GenreRepository genreRepository) {
        this.artisteRepository = artisteRepository;
        this.sceneRepository = sceneRepository;
        this.genreRepository = genreRepository;
    }

    public List<Artiste> findAll() {
        return artisteRepository.findAll();
    }

    public List<Artiste> findByNom(String text) {
        return artisteRepository.findByNomContainingIgnoreCase(text);

    }

    public List<Artiste> findByJour(String text) {
        return artisteRepository.findByJourIgnoreCase(text);
    }
    
    public List<Artiste> findByScene(int sceneId) {
        return artisteRepository.findBySceneId(sceneId);
    }
    
    public List<Artiste> findByGenre(int genreId) {
        return artisteRepository.findByGenreId(genreId);
    }
    
    public Artiste findOneByNom(String text) {
         return artisteRepository.findOneByNomContainingIgnoreCase(text);
    }

//    public List<ArtisteDetail> withDetails(List<Artiste> artistes) {
//        List<Scene> scenes = sceneRepository.findAll();
//        List<Genre> genres = genreRepository.findAll();

//        List<ArtisteDetail> artistsWithDetails = new ArrayList<>();
//        for (Artiste artiste : artistes) {
//            Scene artisteScene = null;
//            for (Scene scene : scenes) {
//                if (scene.getId() == artiste.getScene()) {
//                    artisteScene = scene;
//                    break;
//                }
//            }
//            Genre artisteGenre = null;
//            for (Genre genre : genres) {
//                if (genre.getId() == artiste.getGenre()) {
//                    artisteGenre = genre;
//                    break;
//                }
//            }
//            ArtisteDetail artisteDetail = new ArtisteDetail(artiste, artisteGenre, artisteScene);
//            artistsWithDetails.add(artisteDetail);
//        }
//        return artistsWithDetails;
//    }

     public void create(Artiste artiste){
         artisteRepository.save(artiste);
     }
    
    public void delete(Artiste artiste){
        artisteRepository.delete(artiste);
    }    

    public void modify(Artiste artisteAModifier, ArtisteRequest request){
         artisteAModifier.setJour(request.jour());
         artisteAModifier.setHeure(request.heure());
         artisteRepository.save(artisteAModifier);
    }
}