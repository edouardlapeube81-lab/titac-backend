package com.titac.model;

import jakarta.persistence.*;

@Entity
@Table(name = "temoignages")
public class Temoignage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String qualite;
    private String texte;
    private Integer note;

    public Temoignage() {}

    public Temoignage(String nom, String qualite, String texte, Integer note) {
        this.nom = nom;
        this.qualite = qualite;
        this.texte = texte;
        this.note = note;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getQualite() { return qualite; }
    public void setQualite(String qualite) { this.qualite = qualite; }

    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }

    public Integer getNote() { return note; }
    public void setNote(Integer note) { this.note = note; }
}
