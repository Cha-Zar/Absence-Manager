package com.gestionabsences.dao;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.model.Absence;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des absences
 */
public class AbsenceDAO {
    
    private DatabaseConfig dbConfig;
    
    public AbsenceDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }
    
    /**
     * Créer une nouvelle absence
     */
    public Absence create(Absence absence) throws SQLException {
        String sql = "INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, absence.getIdEtudiant());
            pstmt.setInt(2, absence.getIdEnseignant());
            pstmt.setInt(3, absence.getIdMatiere());
            pstmt.setInt(4, absence.getNumSeance());
            pstmt.setDate(5, Date.valueOf(absence.getDate()));
            pstmt.setBoolean(6, absence.isJustifiee());
            pstmt.setString(7, absence.getMotif());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("La création de l'absence a échoué.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    absence.setIdAbsence(generatedKeys.getInt(1));
                }
            }
            
            return absence;
        }
    }
    
    /**
     * Récupérer une absence par son ID
     */
    public Absence findById(int id) throws SQLException {
        String sql = "SELECT * FROM Absence WHERE id_absence = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToAbsence(rs);
                }
            }
        }
        
        return null;
    }
    
    /**
     * Récupérer toutes les absences
     */
    public List<Absence> findAll() throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT * FROM Absence ORDER BY date DESC, numseance";
        
        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                absences.add(mapResultSetToAbsence(rs));
            }
        }
        
        return absences;
    }
    
    /**
     * Récupérer les absences d'un étudiant
     */
    public List<Absence> findByEtudiant(int idEtudiant) throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT * FROM Absence WHERE id_etudiant = ? ORDER BY date DESC";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idEtudiant);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    absences.add(mapResultSetToAbsence(rs));
                }
            }
        }
        
        return absences;
    }
    
    /**
     * Récupérer les absences par classe
     */
    public List<Absence> findByClasse(int idClasse) throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT a.* FROM Absence a " +
                    "JOIN Etudiant e ON a.id_etudiant = e.id_etudiant " +
                    "WHERE e.id_classe = ? " +
                    "ORDER BY a.date DESC, a.numseance";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClasse);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    absences.add(mapResultSetToAbsence(rs));
                }
            }
        }
        
        return absences;
    }
    
    /**
     * Récupérer les absences par matière
     */
    public List<Absence> findByMatiere(int idMatiere) throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT * FROM Absence WHERE id_matiere = ? ORDER BY date DESC";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idMatiere);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    absences.add(mapResultSetToAbsence(rs));
                }
            }
        }
        
        return absences;
    }
    
    /**
     * Récupérer les absences par date
     */
    public List<Absence> findByDate(LocalDate date) throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT * FROM Absence WHERE date = ? ORDER BY numseance";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    absences.add(mapResultSetToAbsence(rs));
                }
            }
        }
        
        return absences;
    }
    
    /**
     * Récupérer les absences non justifiées d'un étudiant
     */
    public List<Absence> findAbsencesNonJustifiees(int idEtudiant) throws SQLException {
        List<Absence> absences = new ArrayList<>();
        String sql = "SELECT * FROM Absence WHERE id_etudiant = ? AND justifiee = FALSE ORDER BY date DESC";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idEtudiant);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    absences.add(mapResultSetToAbsence(rs));
                }
            }
        }
        
        return absences;
    }
    
    /**
     * Compter les absences non justifiées d'un étudiant
     */
    public int countAbsencesNonJustifiees(int idEtudiant) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Absence WHERE id_etudiant = ? AND justifiee = FALSE";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idEtudiant);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        
        return 0;
    }
    
    /**
     * Justifier une absence
     */
    public boolean justifierAbsence(int idAbsence, String motif) throws SQLException {
        String sql = "UPDATE Absence SET justifiee = TRUE, motif = ? WHERE id_absence = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, motif);
            pstmt.setInt(2, idAbsence);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Annuler une absence (la supprimer)
     */
    public boolean annulerAbsence(int idAbsence) throws SQLException {
        String sql = "DELETE FROM Absence WHERE id_absence = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAbsence);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Mettre à jour une absence
     */
    public boolean update(Absence absence) throws SQLException {
        String sql = "UPDATE Absence SET id_etudiant = ?, id_enseignant = ?, id_matiere = ?, " +
                    "numseance = ?, date = ?, justifiee = ?, motif = ? WHERE id_absence = ?";
        
        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, absence.getIdEtudiant());
            pstmt.setInt(2, absence.getIdEnseignant());
            pstmt.setInt(3, absence.getIdMatiere());
            pstmt.setInt(4, absence.getNumSeance());
            pstmt.setDate(5, Date.valueOf(absence.getDate()));
            pstmt.setBoolean(6, absence.isJustifiee());
            pstmt.setString(7, absence.getMotif());
            pstmt.setInt(8, absence.getIdAbsence());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
    /**
     * Supprimer une absence
     */
    public boolean delete(int id) throws SQLException {
        return annulerAbsence(id);
    }
    
    /**
     * Mapper un ResultSet vers un objet Absence
     */
    private Absence mapResultSetToAbsence(ResultSet rs) throws SQLException {
        Absence absence = new Absence(
            rs.getInt("id_absence"),
            rs.getInt("id_etudiant"),
            rs.getInt("id_enseignant"),
            rs.getInt("id_matiere"),
            rs.getInt("numseance"),
            rs.getDate("date").toLocalDate(),
            rs.getBoolean("justifiee"),
            rs.getString("motif"),
            null // dateEnregistrement sera null si non présent
        );
        
        // Récupérer date_enregistrement si disponible
        Timestamp ts = rs.getTimestamp("date_enregistrement");
        if (ts != null) {
            absence.setDateEnregistrement(ts.toLocalDateTime());
        }
        
        return absence;
    }
}
