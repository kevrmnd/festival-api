package com.ada.festival.service;

import com.ada.festival.dto.SceneRequest;
import com.ada.festival.model.Scene;
import com.ada.festival.repository.SceneRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SceneService {
    private final SceneRepository sceneRepository;

    public SceneService(SceneRepository sceneRepository) {
        this.sceneRepository = sceneRepository;
    }

    public List<Scene> findAll() {
        return sceneRepository.findAll();
    }

    public List<Scene> findByNom(String text) {
        return SceneRepository.findByNomContainingIgnoreCase(text);
    }
    
    public Scene findOneByNom(String text) {
        return SceneRepository.findOneByNomIgnoreCase(text);;
    }
    
    public void create(Scene scene){
        sceneRepository.save(scene);
    }    

    public void modify(Scene sceneAModifier, SceneRequest request){
        sceneAModifier.setCapacite(request.capacite());
        sceneAModifier.setDescription(request.description());
    }

    public void delete(Scene scene){
        sceneRepository.delete(scene);
    }  
}