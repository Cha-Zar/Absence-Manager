package com.gestionabsences.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Classe représentant une absence
 */
public class Absence {
    private int idAbsence;
    private int idEtudiant;
    private int idEnseignant;
    private int idMatiere;
    private int numSeance;
    private LocalDate date;
    private boolean justifiee;
    private String motif;
    private LocalDateTime dateEnregistrement;
    
    // Constructeur par défaut
    public Absence() {
    }
    
    // Constructeur complet
    public Absence(int idAbsence, int idEtudiant, int idEnseignant, int idMatiere, 
                   int numSeance, LocalDate date, boolean justifiee, String motif, LocalDateTime dateEnregistrement) {
        this.idAbsence = idAbsence;
        this.idEtudiant = idEtudiant;
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.numSeance = numSeance;
        this.date = date;
        this.justifiee = justifiee;
        this.motif = motif;
        this.dateEnregistrement = dateEnregistrement;
    }
    
    // Constructeur sans ID
    public Absence(int idEtudiant, int idEnseignant, int idMatiere, 
                   int numSeance, LocalDate date, boolean justifiee, String motif) {
        this.idEtudiant = idEtudiant;
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.numSeance = numSeance;
        this.date = date;
        this.justifiee = justifiee;
        this.motif = motif;
    }
    
    // Getters et Setters
    public int getIdAbsence() {
        return idAbsence;
    }
    
    public void setIdAbsence(int idAbsence) {
        this.idAbsence = idAbsence;
    }
    
    public int getIdEtudiant() {
        return idEtudiant;
    }
    
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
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
    
    public int getNumSeance() {
        return numSeance;
    }
    
    public void setNumSeance(int numSeance) {
        this.numSeance = numSeance;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public boolean isJustifiee() {
        return justifiee;
    }
    
    public void setJustifiee(boolean justifiee) {
        this.justifiee = justifiee;
    }
    
    public String getMotif() {
        return motif;
    }
    
    public void setMotif(String motif) {
        this.motif = motif;
    }
    
    public LocalDateTime getDateEnregistrement() {
        return dateEnregistrement;
    }
    
    public void setDateEnregistrement(LocalDateTime dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Absence absence = (Absence) o;
        return idAbsence == absence.idAbsence;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idAbsence);
    }
    
    @Override
    public String toString() {
        return "Absence{" +
                "idAbsence=" + idAbsence +
                ", idEtudiant=" + idEtudiant +
                ", idEnseignant=" + idEnseignant +
                ", idMatiere=" + idMatiere +
                ", numSeance=" + numSeance +
                ", date=" + date +
                ", justifiee=" + justifiee +
                ", motif='" + motif + '\'' +
                ", dateEnregistrement=" + dateEnregistrement +
                '}';
    }
}
