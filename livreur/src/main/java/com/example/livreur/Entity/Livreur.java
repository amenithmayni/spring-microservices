package com.example.livreur.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "livreurs")
public class Livreur {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String secteur;


    @ElementCollection
    private List<Long> commandesLivrees;


    public Livreur() {}

    public Livreur(Long id, String nom, String secteur, List<Long> commandesLivrees) {
        this.id = id;
        this.nom = nom;
        this.secteur = secteur;
        this.commandesLivrees = commandesLivrees;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSecteur() {
        return secteur;
    }
    public void setSecteur(String secteur) {
        this.secteur = secteur;
    }

    public List<Long> getCommandesLivrees() {
        return commandesLivrees;
    }
    public void setCommandesLivrees(List<Long> commandesLivrees) {
        this.commandesLivrees = commandesLivrees;
    }

    }


