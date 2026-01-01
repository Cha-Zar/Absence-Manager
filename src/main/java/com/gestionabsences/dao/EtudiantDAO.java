package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Etudiant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des étudiants
 */
public class EtudiantDAO {
    
    private DatabaseConfig dbConfig;
    
    public EtudiantDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Créer un nouvel étudiant
     */
    public Etudiant create(Etudiant etudiant) throws SQLException {
        String sql = "INSERT INTO Etudiant (nom, prenom, login, pwd, email, id_classe) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, etudiant.getNom());
            pstmt.setString(2, etudiant.getPrenom());
            pstmt.setString(3, etudiant.getLogin());
            pstmt.setString(4, etudiant.getPwd());
            pstmt.setString(5, etudiant.getEmail());
            pstmt.setInt(6, etudiant.getIdClasse());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("La création de l'étudiant a échoué, aucune ligne affectée.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    etudiant.setIdEtudiant(generatedKeys.getInt(1));
                }
            }
            
            return etudiant;
        }
    }
    
    /**
     * Récupérer un étudiant par son ID
     */
    public Etudiant findById(int id) throws SQLException {
        String sql = "SELECT * FROM Etudiant WHERE id_etudiant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEtudiant(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer un étudiant par son login
     */
    public Etudiant findByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM Etudiant WHERE login = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, login);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEtudiant(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer tous les étudiants
     */
    public List<Etudiant> findAll() throws SQLException {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant ORDER BY nom, prenom";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                etudiants.add(mapResultSetToEtudiant(rs));
            }
        }
        
        return etudiants;
    }
    
    /**
     * Récupérer tous les étudiants d'une classe
     */
    public List<Etudiant> findByClasse(int idClasse) throws SQLException {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant WHERE id_classe = ? ORDER BY nom, prenom";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClasse);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    etudiants.add(mapResultSetToEtudiant(rs));
                }
            }
        }
        
        return etudiants;
    }
    
    /**
     * Mettre à jour un étudiant
     */
    public boolean update(Etudiant etudiant) throws SQLException {
        String sql = "UPDATE Etudiant SET nom = ?, prenom = ?, login = ?, pwd = ?, email = ?, id_classe = ? WHERE id_etudiant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, etudiant.getNom());
            pstmt.setString(2, etudiant.getPrenom());
            pstmt.setString(3, etudiant.getLogin());
            pstmt.setString(4, etudiant.getPwd());
            pstmt.setString(5, etudiant.getEmail());
            pstmt.setInt(6, etudiant.getIdClasse());
            pstmt.setInt(7, etudiant.getIdEtudiant());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Supprimer un étudiant
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Etudiant WHERE id_etudiant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Vérifier si un login existe déjà
     */
    public boolean loginExists(String login) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Etudiant WHERE login = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, login);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Mapper un ResultSet vers un objet Etudiant
     */
    private Etudiant mapResultSetToEtudiant(ResultSet rs) throws SQLException {
        return new Etudiant(
            rs.getInt("id_etudiant"),
            rs.getString("nom"),
            rs.getString("prenom"),
            rs.getString("login"),
            rs.getString("pwd"),
            rs.getString("email"),
            rs.getInt("id_classe")
        );
    }
}
