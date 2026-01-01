package com.gestionabsences.model;

import java.util.Objects;

/**
 * Classe représentant un responsable administratif
 */
public class Responsable {
    private int idResponsable;
    private String nom;
    private String prenom;
    private String login;
    private String pwd;
    private String email;
    
    // Constructeur par défaut
    public Responsable() {
    }
    
    // Constructeur complet
    public Responsable(int idResponsable, String nom, String prenom, String login, String pwd, String email) {
        this.idResponsable = idResponsable;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
    }
    
    // Constructeur sans ID
    public Responsable(String nom, String prenom, String login, String pwd, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
        this.email = email;
    }
    
    // Getters et Setters
    public int getIdResponsable() {
        return idResponsable;
    }
    
    public void setIdResponsable(int idResponsable) {
        this.idResponsable = idResponsable;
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
        Responsable that = (Responsable) o;
        return idResponsable == that.idResponsable;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idResponsable);
    }
    
    @Override
    public String toString() {
        return "Responsable{" +
                "idResponsable=" + idResponsable +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", login='" + login + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
