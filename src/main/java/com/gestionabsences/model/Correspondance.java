package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant la correspondance entre un enseignant, une matière et une classe
 */
public class Correspondance {
    private int idCorrespondance;
    private int idEnseignant;
    private int idMatiere;
    private int idClasse;
    
    // Constructeur par défaut
    public Correspondance() {
    }
    
    // Constructeur complet
    public Correspondance(int idCorrespondance, int idEnseignant, int idMatiere, int idClasse) {
        this.idCorrespondance = idCorrespondance;
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.idClasse = idClasse;
    }
    
    // Constructeur sans ID
    public Correspondance(int idEnseignant, int idMatiere, int idClasse) {
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.idClasse = idClasse;
    }
    
    // Getters et Setters
    public int getIdCorrespondance() {
        return idCorrespondance;
    }
    
    public void setIdCorrespondance(int idCorrespondance) {
        this.idCorrespondance = idCorrespondance;
    }
    
    public int getIdEnseignant() {
        return idEnseignant;
    }
    
    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant = idEnseignant;
    }
    
    public int getIdMatiere() {
        return idMatiere;
    }
    
    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }
    
    public int getIdClasse() {
        return idClasse;
    }
    
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Correspondance that = (Correspondance) o;
        return idCorrespondance == that.idCorrespondance;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idCorrespondance);
    }
    
    @Override
    public String toString() {
        return "Correspondance{" +
                "idCorrespondance=" + idCorrespondance +
                ", idEnseignant=" + idEnseignant +
                ", idMatiere=" + idMatiere +
                ", idClasse=" + idClasse +
                '}';
    }
}
