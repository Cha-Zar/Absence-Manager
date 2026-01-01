package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Responsable;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour les responsables
 */
public class ResponsableDAO {
    
    private DatabaseConfig dbConfig;
    
    public ResponsableDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Trouver un responsable par login
     */
    public Responsable findByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM Responsable WHERE login = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, login);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Responsable(
                        rs.getInt("id_responsable"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("login"),
                        rs.getString("pwd"),
                        rs.getString("email")
                    );
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer tous les responsables
     */
    public List<Responsable> findAll() throws SQLException {
        List<Responsable> responsables = new ArrayList<>();
        String sql = "SELECT * FROM Responsable ORDER BY nom, prenom";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                responsables.add(new Responsable(
                    rs.getInt("id_responsable"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd"),
                    rs.getString("email")
                ));
            }
        }
        
        return responsables;
    }
}
