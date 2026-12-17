package com.ada.festival.model;

 import jakarta.persistence.*;

@Entity
public class Artiste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String jour;
    private String heure;
     @Column(name = "genre_id") private Integer genreId;
     @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "genre_id", insertable = false, updatable = false)
     private Genre genre;
     @Column(name = "scene_id")
     private Integer sceneId;
     @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "scene_id", insertable = false, updatable = false)
     private Scene scene;

    public Artiste() {}

    public Artiste(String nom, String jour, String heure, Genre genre, Scene scene){
        this.nom = nom;
        this.jour = jour;
        this.heure = heure;
        this.genre = genre;
        this.scene = scene;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getJour() { return jour; }
    public String getHeure() { return heure; }
    public Integer getSceneId() { return sceneId; }
    public Genre getGenreId() { return genre; }
    public Genre getGenre() { return genre; }
    public Scene getScene() { return scene; }

    public String describe() {
        return "#" + id + " " + nom + " - " + jour + " " + heure;
    }

    public void setJour(String jour) {
        this.jour = jour;
    }

    public void setHeure(String heure) {
       this.heure = heure;
    }
}