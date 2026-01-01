package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant un étudiant
 */
public class Etudiant {
    private int idEtudiant;
    private String nom;
    private String prenom;
    private String login;
    private String pwd;
    private String email;
    private int idClasse;
    
    // Constructeur par défaut
    public Etudiant() {
    }
    
    // Constructeur complet
    public Etudiant(int idEtudiant, String nom, String prenom, String login, String pwd, String email, int idClasse) {
        this.idEtudiant = idEtudiant;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
        this.idClasse = idClasse;
    }
    
    // Constructeur sans ID (pour insertion)
    public Etudiant(String nom, String prenom, String login, String pwd, String email, int idClasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
        this.idClasse = idClasse;
    }
    
    // Getters et Setters
    public int getIdEtudiant() {
        return idEtudiant;
    }
    
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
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
    
    public int getIdClasse() {
        return idClasse;
    }
    
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    public String getNomComplet() {
        return prenom + " " + nom;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return idEtudiant == etudiant.idEtudiant;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idEtudiant);
    }
    
    @Override
    public String toString() {
        return "Etudiant{" +
                "idEtudiant=" + idEtudiant +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", login='" + login + '\'' +
                ", email='" + email + '\'' +
                ", idClasse=" + idClasse +
                '}';
    }
}
