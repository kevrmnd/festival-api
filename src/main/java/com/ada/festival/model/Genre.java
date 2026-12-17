package com.ada.festival.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String description;

    public Genre() {}

    public Genre(String nom, String description){
        this.nom = nom;
        this.description = description;
    }

    public int getId(){ return id; }
    public String getNom(){ return nom; }
    public String getDescription(){ return description; }

    public void setDescription(String description){ this.description = description; }
}
