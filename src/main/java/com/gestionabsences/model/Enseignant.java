package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant un enseignant
 */
public class Enseignant {
    private int idEnseignant;
    private String nom;
    private String prenom;
    private String login;
    private String pwd;
    private String email;
    
    // Constructeur par défaut
    public Enseignant() {
    }
    
    // Constructeur complet
    public Enseignant(int idEnseignant, String nom, String prenom, String login, String pwd, String email) {
        this.idEnseignant = idEnseignant;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
    }
    
    // Constructeur sans ID
    public Enseignant(String nom, String prenom, String login, String pwd, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
    }
    
    // Getters et Setters
    public int getIdEnseignant() {
        return idEnseignant;
    }
    
    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant = idEnseignant;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getPwd() {
        return pwd;
    }
    
    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getNomComplet() {
        return prenom + " " + nom;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Enseignant that = (Enseignant) o;
        return idEnseignant == that.idEnseignant;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idEnseignant);
    }
    
    @Override
    public String toString() {
        return "Enseignant{" +
                "idEnseignant=" + idEnseignant +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", login='" + login + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
