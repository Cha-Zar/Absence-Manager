package com.gestionabsences.ui;

import com.gestionabsences.dao.EtudiantDAO;
import com.gestionabsences.dao.EnseignantDAO;
import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.model.Responsable;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Enseignant;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Menu d'administration - Interface Responsable
 */
public class MenuResponsableFrame extends JFrame {
    
    private Responsable responsable;
    private EtudiantDAO etudiantDAO;
    private EnseignantDAO enseignantDAO;
    private AbsenceDAO absenceDAO;
    
    public MenuResponsableFrame(Responsable responsable) {
        this.responsable = responsable;
        this.etudiantDAO = new EtudiantDAO();
        this.enseignantDAO = new EnseignantDAO();
        this.absenceDAO = new AbsenceDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Panneau d'Administration - " + responsable.getNomComplet());
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(6, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Titre
        JLabel titleLabel = new JLabel("PANNEAU D'ADMINISTRATION", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(titleLabel);
        
        // Bouton 1: Voir tous les étudiants
        JButton viewStudentsButton = new JButton("📋 Voir tous les Étudiants");
        viewStudentsButton.setFont(new Font("Arial", Font.PLAIN, 14));
        viewStudentsButton.addActionListener(e -> showAllStudents());
        mainPanel.add(viewStudentsButton);
        
        // Bouton 2: Voir tous les enseignants
        JButton viewTeachersButton = new JButton("👨‍🏫 Voir tous les Enseignants");
        viewTeachersButton.setFont(new Font("Arial", Font.PLAIN, 14));
        viewTeachersButton.addActionListener(e -> showAllTeachers());
        mainPanel.add(viewTeachersButton);
        
        // Bouton 3: Statistiques globales
        JButton statsButton = new JButton("📊 Statistiques Globales");
        statsButton.setFont(new Font("Arial", Font.PLAIN, 14));
        statsButton.addActionListener(e -> showGlobalStats());
        mainPanel.add(statsButton);
        
        // Bouton 4: Top absences
        JButton topAbsencesButton = new JButton("🚨 Top Absences Non Justifiées");
        topAbsencesButton.setFont(new Font("Arial", Font.PLAIN, 14));
        topAbsencesButton.addActionListener(e -> showTopAbsences());
        mainPanel.add(topAbsencesButton);
        
        // Bouton Déconnexion
        JButton logoutButton = new JButton("🚪 Déconnexion");
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 14));
        logoutButton.setBackground(new Color(255, 100, 100));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> logout());
        mainPanel.add(logoutButton);
        
        add(mainPanel);
    }
    
    private void showAllStudents() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            StringBuilder sb = new StringBuilder();
            sb.append("LISTE DE TOUS LES ÉTUDIANTS\n");
            sb.append("============================\n\n");
            
            for (Etudiant e : etudiants) {
                sb.append("ID: ").append(e.getIdEtudiant()).append("\n");
                sb.append("Nom: ").append(e.getNomComplet()).append("\n");
                sb.append("Email: ").append(e.getEmail()).append("\n");
                sb.append("Classe: ").append(e.getIdClasse()).append("\n");
                sb.append("---\n");
            }
            
            showTextDialog("Étudiants", sb.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showAllTeachers() {
        try {
            List<Enseignant> enseignants = enseignantDAO.findAll();
            
            StringBuilder sb = new StringBuilder();
            sb.append("LISTE DE TOUS LES ENSEIGNANTS\n");
            sb.append("==============================\n\n");
            
            for (Enseignant e : enseignants) {
                sb.append("ID: ").append(e.getIdEnseignant()).append("\n");
                sb.append("Nom: ").append(e.getNomComplet()).append("\n");
                sb.append("Email: ").append(e.getEmail()).append("\n");
                sb.append("---\n");
            }
            
            showTextDialog("Enseignants", sb.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showGlobalStats() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            StringBuilder sb = new StringBuilder();
            sb.append("STATISTIQUES GLOBALES\n");
            sb.append("====================\n\n");
            
            sb.append("Total Étudiants: ").append(etudiants.size()).append("\n");
            
            int totalAbsences = 0;
            int totalNonJustifiees = 0;
            
            for (Etudiant e : etudiants) {
                List<com.gestionabsences.model.Absence> absences = absenceDAO.findByEtudiant(e.getIdEtudiant());
                totalAbsences += absences.size();
                for (com.gestionabsences.model.Absence a : absences) {
                    if (!a.isJustifiee()) {
                        totalNonJustifiees++;
                    }
                }
            }
            
            sb.append("Total Absences: ").append(totalAbsences).append("\n");
            sb.append("Absences Non Justifiées: ").append(totalNonJustifiees).append("\n");
            sb.append("Taux de justification: ").append(String.format("%.1f%%", 
                (totalAbsences > 0 ? ((totalAbsences - totalNonJustifiees) * 100.0 / totalAbsences) : 0))).append("\n");
            
            showTextDialog("Statistiques", sb.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showTopAbsences() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            StringBuilder sb = new StringBuilder();
            sb.append("TOP ABSENCES NON JUSTIFIÉES\n");
            sb.append("============================\n\n");
            
            // Compter pour chaque étudiant
            java.util.Map<String, Integer> absenceCount = new java.util.HashMap<>();
            for (Etudiant e : etudiants) {
                List<com.gestionabsences.model.Absence> absences = absenceDAO.findByEtudiant(e.getIdEtudiant());
                int count = 0;
                for (com.gestionabsences.model.Absence a : absences) {
                    if (!a.isJustifiee()) {
                        count++;
                    }
                }
                if (count > 0) {
                    absenceCount.put(e.getNomComplet() + " (" + e.getEmail() + ")", count);
                }
            }
            
            // Trier et afficher
            absenceCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(10)
                .forEach(entry -> sb.append(entry.getKey()).append(": ").append(entry.getValue()).append(" absences\n"));
            
            if (absenceCount.isEmpty()) {
                sb.append("Aucune absence non justifiée!");
            }
            
            showTextDialog("Top Absences", sb.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showTextDialog(String title, String text) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(600, 450);
        dialog.setLocationRelativeTo(this);
        
        JTextArea textArea = new JTextArea(text);
        textArea.setEditable(false);
        textArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        textArea.setBackground(new Color(250, 250, 245));
        textArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 120), 2));
        dialog.add(scrollPane);
        
        dialog.setVisible(true);
    }
    
    private void logout() {
        this.dispose();
        new LoginFrame().setVisible(true);
    }
}
