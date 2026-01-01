package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Enseignant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des enseignants
 */
public class EnseignantDAO {
    
    private DatabaseConfig dbConfig;
    
    public EnseignantDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Créer un nouvel enseignant
     */
    public Enseignant create(Enseignant enseignant) throws SQLException {
        String sql = "INSERT INTO Enseignant (nom, prenom, login, pwd, email) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, enseignant.getNom());
            pstmt.setString(2, enseignant.getPrenom());
            pstmt.setString(3, enseignant.getLogin());
            pstmt.setString(4, enseignant.getPwd());
            pstmt.setString(5, enseignant.getEmail());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("La création de l'enseignant a échoué.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    enseignant.setIdEnseignant(generatedKeys.getInt(1));
                }
            }
            
            return enseignant;
        }
    }
    
    /**
     * Récupérer un enseignant par son ID
     */
    public Enseignant findById(int id) throws SQLException {
        String sql = "SELECT * FROM Enseignant WHERE id_enseignant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEnseignant(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer un enseignant par son login
     */
    public Enseignant findByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM Enseignant WHERE login = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, login);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEnseignant(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer tous les enseignants
     */
    public List<Enseignant> findAll() throws SQLException {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT * FROM Enseignant ORDER BY nom, prenom";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                enseignants.add(mapResultSetToEnseignant(rs));
            }
        }
        
        return enseignants;
    }
    
    /**
     * Récupérer les enseignants qui enseignent une matière spécifique
     */
    public List<Enseignant> findByMatiere(int idMatiere) throws SQLException {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT DISTINCT e.* FROM Enseignant e " +
                    "JOIN Correspondance c ON e.id_enseignant = c.id_enseignant " +
                    "WHERE c.id_matiere = ? " +
                    "ORDER BY e.nom, e.prenom";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idMatiere);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    enseignants.add(mapResultSetToEnseignant(rs));
                }
            }
        }
        
        return enseignants;
    }
    
    /**
     * Mettre à jour un enseignant
     */
    public boolean update(Enseignant enseignant) throws SQLException {
        String sql = "UPDATE Enseignant SET nom = ?, prenom = ?, login = ?, pwd = ?, email = ? WHERE id_enseignant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, enseignant.getNom());
            pstmt.setString(2, enseignant.getPrenom());
            pstmt.setString(3, enseignant.getLogin());
            pstmt.setString(4, enseignant.getPwd());
            pstmt.setString(5, enseignant.getEmail());
            pstmt.setInt(6, enseignant.getIdEnseignant());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Supprimer un enseignant
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Enseignant WHERE id_enseignant = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Mapper un ResultSet vers un objet Enseignant
     */
    private Enseignant mapResultSetToEnseignant(ResultSet rs) throws SQLException {
        return new Enseignant(
            rs.getInt("id_enseignant"),
            rs.getString("nom"),
            rs.getString("prenom"),
            rs.getString("login"),
            rs.getString("pwd"),
            rs.getString("email")
        );
    }
}
