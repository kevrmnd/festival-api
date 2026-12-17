package com.ada.festival.model;

// import jakarta.persistence.Column;
import jakarta.persistence.Entity;
// import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

@Entity
public class Artiste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String jour;
    private String heure;
    // @Column(name = "genre_id")
    private Integer genreId;
    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "genre_id", insertable = false, updatable = false)
    // private Genre genre;
    // @Column(name = "scene_id")
    private Integer sceneId;
    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "scene_id", insertable = false, updatable = false)
    // private Genre scene;

    public Artiste() {}

    public Artiste(String nom, String jour, String heure, Integer genreId, Integer sceneId){
        this.nom = nom;
        this.jour = jour;
        this.heure = heure;
        this.genreId = genreId;
        this.sceneId = sceneId;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getJour() { return jour; }
    public String getHeure() { return heure; }
    public int getGenreId() { return genreId; }
    public int getSceneId() { return sceneId; }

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