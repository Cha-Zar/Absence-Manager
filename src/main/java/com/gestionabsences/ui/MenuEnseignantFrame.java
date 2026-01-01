package com.gestionabsences.ui;

import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.dao.ClasseDAO;
import com.gestionabsences.dao.EtudiantDAO;
import com.gestionabsences.model.Absence;
import com.gestionabsences.model.Classe;
import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Etudiant;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Menu Enseignant - INTERFACE SIMPLE
 */
public class MenuEnseignantFrame extends JFrame {
    
    private Enseignant enseignant;
    private ClasseDAO classeDAO;
    private EtudiantDAO etudiantDAO;
    private AbsenceDAO absenceDAO;
    
    public MenuEnseignantFrame(Enseignant enseignant) {
        this.enseignant = enseignant;
        this.classeDAO = new ClasseDAO();
        this.etudiantDAO = new EtudiantDAO();
        this.absenceDAO = new AbsenceDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Menu Enseignant - " + enseignant.getNomComplet());
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(6, 1, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        mainPanel.setBackground(new Color(250, 250, 245));
        
        // Titre avec style rétro
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(250, 250, 245));
        JLabel titleLabel = new JLabel("═══ MENU ENSEIGNANT ═══", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 18));
        titleLabel.setForeground(new Color(40, 80, 40));
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        JLabel userLabel = new JLabel("Prof. " + enseignant.getNomComplet(), SwingConstants.CENTER);
        userLabel.setFont(new Font("Courier New", Font.ITALIC, 12));
        userLabel.setForeground(new Color(100, 100, 100));
        titlePanel.add(userLabel, BorderLayout.SOUTH);
        mainPanel.add(titlePanel);
        
        // Bouton 1: Marquer des absences
        JButton absenceBtn = new JButton("[1] ✎ Marquer des Absences");
        absenceBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        absenceBtn.setBackground(new Color(100, 150, 100));
        absenceBtn.setForeground(Color.WHITE);
        absenceBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 120, 70), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        absenceBtn.setFocusPainted(false);
        absenceBtn.addActionListener(e -> marquerAbsences());
        mainPanel.add(absenceBtn);
        
        // Bouton 2: Consulter absences
        JButton consultBtn = new JButton("[2] ◉ Consulter les Absences");
        consultBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        consultBtn.setBackground(new Color(100, 130, 180));
        consultBtn.setForeground(Color.WHITE);
        consultBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 100, 150), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        consultBtn.setFocusPainted(false);
        consultBtn.addActionListener(e -> consulterAbsences());
        mainPanel.add(consultBtn);
        
        // Bouton 3: Statistiques simples
        JButton statsBtn = new JButton("[3] ▣ Statistiques Simples");
        statsBtn.setFont(new Font("Courier New", Font.BOLD, 14));
        statsBtn.setBackground(new Color(150, 100, 150));
        statsBtn.setForeground(Color.WHITE);
        statsBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(120, 70, 120), 3),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        statsBtn.setFocusPainted(false);
        statsBtn.addActionListener(e -> afficherStats());
        mainPanel.add(statsBtn);
        
        // Espace vide pour séparer
        JLabel spacer = new JLabel("");
        spacer.setBackground(new Color(250, 250, 245));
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
    
    private void marquerAbsences() {
        try {
            // Sélectionner une classe
            List<Classe> classes = classeDAO.findAll();
            String[] classesArray = classes.stream()
                .map(c -> c.getIdClasse() + " - " + c.getLibelle())
                .toArray(String[]::new);
            
            String selectedClasse = (String) JOptionPane.showInputDialog(
                this,
                "Sélectionnez une classe:",
                "Classe",
                JOptionPane.QUESTION_MESSAGE,
                null,
                classesArray,
                classesArray[0]
            );
            
            if (selectedClasse == null) return;
            
            int idClasse = Integer.parseInt(selectedClasse.split(" - ")[0]);
            List<Etudiant> etudiants = etudiantDAO.findByClasse(idClasse);
            
            // Créer une fenêtre simple avec checkboxes
            JDialog dialog = new JDialog(this, "Marquer les absents", true);
            dialog.setSize(400, 500);
            dialog.setLocationRelativeTo(this);
            
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            
            JCheckBox[] checkBoxes = new JCheckBox[etudiants.size()];
            for (int i = 0; i < etudiants.size(); i++) {
                Etudiant e = etudiants.get(i);
                checkBoxes[i] = new JCheckBox(e.getNomComplet());
                panel.add(checkBoxes[i]);
            }
            
            JButton saveBtn = new JButton("Enregistrer les absences");
            saveBtn.addActionListener(e -> {
                int count = 0;
                for (int i = 0; i < checkBoxes.length; i++) {
                    if (checkBoxes[i].isSelected()) {
                        try {
                            Absence absence = new Absence(
                                etudiants.get(i).getIdEtudiant(),
                                enseignant.getIdEnseignant(),
                                1, // ID matière par défaut
                                1, // Numéro séance
                                LocalDate.now(),
                                false,
                                null
                            );
                            absenceDAO.create(absence);
                            count++;
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }
                }
                JOptionPane.showMessageDialog(dialog, 
                    count + " absence(s) enregistrée(s)");
                dialog.dispose();
            });
            
            JScrollPane scrollPane = new JScrollPane(panel);
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(saveBtn, BorderLayout.SOUTH);
            dialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void consulterAbsences() {
        try {
            List<Absence> absences = absenceDAO.findAll();
            StringBuilder sb = new StringBuilder();
            sb.append("Total des absences: ").append(absences.size()).append("\n\n");
            
            for (Absence a : absences) {
                Etudiant e = etudiantDAO.findById(a.getIdEtudiant());
                sb.append("- ").append(e.getNomComplet())
                  .append(" le ").append(a.getDate())
                  .append(a.isJustifiee() ? " (Justifiée)" : " (Non justifiée)")
                  .append("\n");
            }
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(500, 400));
            
            JOptionPane.showMessageDialog(this, scrollPane, 
                "Liste des Absences", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void afficherStats() {
        try {
            List<Classe> classes = classeDAO.findAll();
            StringBuilder sb = new StringBuilder();
            sb.append("STATISTIQUES SIMPLES\n\n");
            
            for (Classe c : classes) {
                List<Etudiant> etudiants = etudiantDAO.findByClasse(c.getIdClasse());
                int totalAbsences = 0;
                for (Etudiant e : etudiants) {
                    totalAbsences += absenceDAO.findByEtudiant(e.getIdEtudiant()).size();
                }
                sb.append(c.getLibelle()).append(": ")
                  .append(totalAbsences).append(" absences\n");
            }
            
            JOptionPane.showMessageDialog(this, sb.toString(), 
                "Statistiques", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
