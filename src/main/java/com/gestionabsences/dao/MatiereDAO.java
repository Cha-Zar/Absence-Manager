package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Matiere;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour les matières
 */
public class MatiereDAO {
    
    private DatabaseConfig dbConfig;
    
    public MatiereDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Récupérer une matière par ID
     */
    public Matiere findById(int id) throws SQLException {
        String sql = "SELECT * FROM Matiere WHERE id_matiere = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Matiere(
                        rs.getInt("id_matiere"),
                        rs.getString("libelle"),
                        rs.getString("code"),
                        rs.getString("description")
                    );
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer toutes les matières
     */
    public List<Matiere> findAll() throws SQLException {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT * FROM Matiere ORDER BY libelle";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                matieres.add(new Matiere(
                    rs.getInt("id_matiere"),
                    rs.getString("libelle"),
                    rs.getString("code"),
                    rs.getString("description")
                ));
            }
        }
        
        return matieres;
    }
}
