package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Classe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des classes
 */
public class ClasseDAO {
    
    private DatabaseConfig dbConfig;
    
    public ClasseDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Créer une nouvelle classe
     */
    public Classe create(Classe classe) throws SQLException {
        String sql = "INSERT INTO Classe (libelle, niveau, filiere) VALUES (?, ?, ?)";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, classe.getLibelle());
            pstmt.setString(2, classe.getNiveau());
            pstmt.setString(3, classe.getFiliere());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("La création de la classe a échoué.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    classe.setIdClasse(generatedKeys.getInt(1));
                }
            }
            
            return classe;
        }
    }
    
    /**
     * Récupérer une classe par son ID
     */
    public Classe findById(int id) throws SQLException {
        String sql = "SELECT * FROM Classe WHERE id_classe = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToClasse(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer toutes les classes
     */
    public List<Classe> findAll() throws SQLException {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe ORDER BY niveau, filiere, libelle";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                classes.add(mapResultSetToClasse(rs));
            }
        }
        
        return classes;
    }
    
    /**
     * Récupérer les classes par niveau
     */
    public List<Classe> findByNiveau(String niveau) throws SQLException {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe WHERE niveau = ? ORDER BY filiere, libelle";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, niveau);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    classes.add(mapResultSetToClasse(rs));
                }
            }
        }
        
        return classes;
    }
    
    /**
     * Récupérer les classes par filière
     */
    public List<Classe> findByFiliere(String filiere) throws SQLException {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe WHERE filiere = ? ORDER BY niveau, libelle";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, filiere);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    classes.add(mapResultSetToClasse(rs));
                }
            }
        }
        
        return classes;
    }
    
    /**
     * Mettre à jour une classe
     */
    public boolean update(Classe classe) throws SQLException {
        String sql = "UPDATE Classe SET libelle = ?, niveau = ?, filiere = ? WHERE id_classe = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, classe.getLibelle());
            pstmt.setString(2, classe.getNiveau());
            pstmt.setString(3, classe.getFiliere());
            pstmt.setInt(4, classe.getIdClasse());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Supprimer une classe
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Classe WHERE id_classe = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Mapper un ResultSet vers un objet Classe
     */
    private Classe mapResultSetToClasse(ResultSet rs) throws SQLException {
        return new Classe(
            rs.getInt("id_classe"),
            rs.getString("libelle"),
            rs.getString("niveau"),
            rs.getString("filiere")
        );
    }
}
