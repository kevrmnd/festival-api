package com.ada.festival.service;

import com.ada.festival.dto.GenreRequest;
import com.ada.festival.model.Artiste;
import com.ada.festival.model.Genre;
import com.ada.festival.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GenreService {
    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository){
        this.genreRepository = genreRepository;
    }

    public List<Genre> findAll(){ return genreRepository.findAll();}

    public List<Genre> findByNom(String text){
        return genreRepository.findByNomContainingIgnoreCase(text);
    }
    
    public Genre findOneByNom(String text) {
        return genreRepository.findOneByNomIgnoreCase(text);
    }
        
    public void create(Genre genre){
        genreRepository.save(genre);
    }

    public void modify(Genre genreAModifier, GenreRequest request){
        genreAModifier.setDescription(request.description());
        genreRepository.save(genreAModifier);
    }

    public void delete(Genre genre){
        genreRepository.delete(genre);
    }
}

