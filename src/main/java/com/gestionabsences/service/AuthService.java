package com.gestionabsences.service;

import com.gestionabsences.dao.EtudiantDAO;
import com.gestionabsences.dao.EnseignantDAO;
import com.gestionabsences.dao.ResponsableDAO;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Responsable;

import java.sql.SQLException;

/**
 * Service d'authentification - SIMPLE
 */
public class AuthService {
    
    private EtudiantDAO etudiantDAO;
    private EnseignantDAO enseignantDAO;
    private ResponsableDAO responsableDAO;
    
    public AuthService() {
        this.etudiantDAO = new EtudiantDAO();
        this.enseignantDAO = new EnseignantDAO();
        this.responsableDAO = new ResponsableDAO();
    }
    
    /**
     * Authentifier un étudiant
     */
    public Etudiant loginEtudiant(String login, String password) {
        try {
            Etudiant etudiant = etudiantDAO.findByLogin(login);
            if (etudiant != null && etudiant.getPwd().equals(password)) {
                return etudiant;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Authentifier un enseignant
     */
    public Enseignant loginEnseignant(String login, String password) {
        try {
            Enseignant enseignant = enseignantDAO.findByLogin(login);
            if (enseignant != null && enseignant.getPwd().equals(password)) {
                return enseignant;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Authentifier un responsable/admin
     */
    public Responsable loginResponsable(String login, String password) {
        try {
            Responsable responsable = responsableDAO.findByLogin(login);
            if (responsable != null && responsable.getPwd().equals(password)) {
                return responsable;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion: " + e.getMessage());
        }
        return null;
    }
}
