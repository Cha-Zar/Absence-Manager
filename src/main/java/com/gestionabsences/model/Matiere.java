package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant une matière
 */
public class Matiere {
    private int idMatiere;
    private String libelle;
    private String code;
    private String description;
    
    // Constructeur par défaut
    public Matiere() {
    }
    
    // Constructeur complet
    public Matiere(int idMatiere, String libelle, String code, String description) {
        this.idMatiere = idMatiere;
        this.libelle = libelle;
        this.code = code;
        this.description = description;
    }
    
    // Constructeur sans ID
    public Matiere(String libelle, String code, String description) {
        this.libelle = libelle;
        this.code = code;
        this.description = description;
    }
    
    // Getters et Setters
    public int getIdMatiere() {
        return idMatiere;
    }
    
    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }
    
    public String getLibelle() {
        return libelle;
    }
    
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Matiere matiere = (Matiere) o;
        return idMatiere == matiere.idMatiere;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idMatiere);
    }
    
    @Override
    public String toString() {
        return "Matiere{" +
                "idMatiere=" + idMatiere +
                ", libelle='" + libelle + '\'' +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
