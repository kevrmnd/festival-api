package com.ada.festival.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Scene {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private int capacite;
    private String description;

    public Scene() {}

    public Scene(String nom, int capacite, String description) {
        this.nom = nom;
        this.capacite = capacite;
        this.description = description;
    }

    public int getId() { return id; }

    public String getNom() { return nom; }

    public int getCapacite() { return capacite; }

    public String getDescription() { return description; }
    
    public void setCapacite(int capacite){
        this.capacite = capacite;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
