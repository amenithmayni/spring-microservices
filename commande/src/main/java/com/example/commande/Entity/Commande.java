package com.example.commande.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "commandes")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private String location;

    private String nomClient;

    private Long idLivreur;

    // Constructors
    public Commande() {}

    public Commande(Long id, LocalDate date, String location, String nomClient, Long idLivreur) {
        this.id = id;
        this.date = date;
        this.location = location;
        this.nomClient = nomClient;
        this.idLivreur = idLivreur;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public Long getIdLivreur() { return idLivreur; }
    public void setIdLivreur(Long idLivreur) { this.idLivreur = idLivreur; }
}

