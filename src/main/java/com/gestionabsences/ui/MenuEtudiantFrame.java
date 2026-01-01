package com.gestionabsences.ui;

import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.model.Absence;
import com.gestionabsences.model.Etudiant;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Menu Étudiant - INTERFACE SIMPLE
 */
public class MenuEtudiantFrame extends JFrame {
    
    private Etudiant etudiant;
    private AbsenceDAO absenceDAO;
    
    public MenuEtudiantFrame(Etudiant etudiant) {
        this.etudiant = etudiant;
        this.absenceDAO = new AbsenceDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Menu Étudiant - " + etudiant.getNomComplet());
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 1, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        mainPanel.setBackground(new Color(245, 250, 250));
        
        // Titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(245, 250, 250));
        JLabel titleLabel = new JLabel("═══ MENU ÉTUDIANT ═══", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 18));
        titleLabel.setForeground(new Color(40, 80, 120));
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        JLabel userLabel = new JLabel(etudiant.getNomComplet() + " - " + etudiant.getEmail(), SwingConstants.CENTER);
        userLabel.setFont(new Font("Courier New", Font.ITALIC, 11));
        userLabel.setForeground(new Color(100, 100, 100));
        titlePanel.add(userLabel, BorderLayout.SOUTH);
        mainPanel.add(titlePanel);
        
        // Bouton: Mes absences
        JButton absencesBtn = new JButton("[1] ◉ Consulter Mes Absences");
        absencesBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        absencesBtn.setBackground(new Color(100, 140, 180));
        absencesBtn.setForeground(Color.WHITE);
        absencesBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 110, 150), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        absencesBtn.setFocusPainted(false);
        absencesBtn.addActionListener(e -> afficherMesAbsences());
        mainPanel.add(absencesBtn);
        
        // Bouton: Mes stats
        JButton statsBtn = new JButton("[2] ▣ Mes Statistiques");
        statsBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        statsBtn.setBackground(new Color(120, 100, 160));
        statsBtn.setForeground(Color.WHITE);
        statsBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(90, 70, 130), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        statsBtn.setFocusPainted(false);
        statsBtn.addActionListener(e -> afficherMesStats());
        mainPanel.add(statsBtn);
        
        // Espace vide
        JLabel spacer = new JLabel("");
        spacer.setBackground(new Color(245, 250, 250));
        mainPanel.add(spacer);
        
        // Bouton Déconnexion
        JButton logoutBtn = new JButton("[X] Déconnexion");
        logoutBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        logoutBtn.setBackground(new Color(180, 80, 80));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(150, 50, 50), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        mainPanel.add(logoutBtn);
        
        add(mainPanel);
    }
    
    private void afficherMesAbsences() {
        try {
            List<Absence> absences = absenceDAO.findByEtudiant(etudiant.getIdEtudiant());
            
            if (absences.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Vous n'avez aucune absence enregistrée!", 
                    "Mes Absences", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("┌──────────────────────────\n");
            sb.append("│  VOS ABSENCES       │\n");
            sb.append("└──────────────────────────\n\n");
            
            for (Absence a : absences) {
                sb.append("► Date: ").append(a.getDate())
                  .append(" | Séance ").append(a.getNumSeance());
                if (a.isJustifiee()) {
                    sb.append("\n  ✓ Justifiée: ").append(a.getMotif());
                } else {
                    sb.append("\n  ✗ NON JUSTIFIÉE");
                }
                sb.append("\n\n");
            }
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Courier New", Font.PLAIN, 12));
            textArea.setBackground(new Color(250, 250, 245));
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(500, 350));
            
            JOptionPane.showMessageDialog(this, scrollPane, 
                "Mes Absences", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void afficherMesStats() {
        try {
            int totalAbsences = absenceDAO.findByEtudiant(etudiant.getIdEtudiant()).size();
            int absencesNonJustifiees = absenceDAO.countAbsencesNonJustifiees(etudiant.getIdEtudiant());
            int absencesJustifiees = totalAbsences - absencesNonJustifiees;
            
            String message = "VOS STATISTIQUES\n\n" +
                           "Total absences: " + totalAbsences + "\n" +
                           "Absences justifiées: " + absencesJustifiees + "\n" +
                           "Absences NON justifiées: " + absencesNonJustifiees + "\n\n";
            
            if (absencesNonJustifiees >= 3) {
                message += "⚠️ ATTENTION: Vous avez beaucoup d'absences non justifiées!";
            } else {
                message += "✓ Votre situation est bonne.";
            }
            
            JOptionPane.showMessageDialog(this, message, 
                "Mes Statistiques", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
