package com.ada.festival.repository;

import java.util.ArrayList;
import java.util.List;

import com.ada.festival.model.Artiste;
import com.ada.festival.model.Scene;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface SceneRepository extends JpaRepository<Scene, Integer> {
    public List<Scene>findByNomContainingIgnoreCase(String text);
    public Scene findOneByNomContainingIgnoreCase(String text);

//    public List<Scene> findAll() {
//        return scenes;
//    }
//
//    public void delete(Scene scene) {
//        scenes.remove(scene);
//    }
//
//    public void create(Scene scene){
//        scenes.add(scene);
//    }
}
