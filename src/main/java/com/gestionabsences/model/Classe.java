package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant une classe d'étudiants
 */
public class Classe {
    private int idClasse;
    private String libelle;
    private String niveau;
    private String filiere;
    
    // Constructeur par défaut
    public Classe() {
    }
    
    // Constructeur complet
    public Classe(int idClasse, String libelle, String niveau, String filiere) {
        this.idClasse = idClasse;
        this.libelle = libelle;
        this.niveau = niveau;
        this.filiere = filiere;
    }
    
    // Constructeur sans ID
    public Classe(String libelle, String niveau, String filiere) {
        this.libelle = libelle;
        this.niveau = niveau;
        this.filiere = filiere;
    }
    
    // Getters et Setters
    public int getIdClasse() {
        return idClasse;
    }
    
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    public String getLibelle() {
        return libelle;
    }
    
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    public String getNiveau() {
        return niveau;
    }
    
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    
    public String getFiliere() {
        return filiere;
    }
    
    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }
    
    public String getLibelleComplet() {
        return libelle + " - " + niveau + " - " + filiere;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Classe classe = (Classe) o;
        return idClasse == classe.idClasse;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idClasse);
    }
    
    @Override
    public String toString() {
        return "Classe{" +
                "idClasse=" + idClasse +
                ", libelle='" + libelle + '\'' +
                ", niveau='" + niveau + '\'' +
                ", filiere='" + filiere + '\'' +
                '}';
    }
}
