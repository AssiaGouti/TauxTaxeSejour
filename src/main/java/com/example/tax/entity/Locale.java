package com.example.tax.entity;


import jakarta.persistence.*;

@Entity

public class Locale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private String libelle;

    @ManyToOne
    private Rue rue;

    private String complementAdresse;

    public Locale() {
    }

    public Locale(Long id, String reference, String libelle,
                  Rue rue, String complementAdresse) {
        this.id = id;
        this.reference = reference;
        this.libelle = libelle;
        this.rue = rue;
        this.complementAdresse = complementAdresse;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Rue getRue() {
        return rue;
    }

    public void setRue(Rue rue) {
        this.rue = rue;
    }

    public String getComplementAdresse() {
        return complementAdresse;
    }

    public void setComplementAdresse(String complementAdresse) {
        this.complementAdresse = complementAdresse;
    }
}
