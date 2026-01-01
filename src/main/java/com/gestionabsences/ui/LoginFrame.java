package com.gestionabsences.ui;

import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Responsable;
import com.gestionabsences.service.AuthService;

import javax.swing.*;
import java.awt.*;

/**
 * Fenêtre de connexion - INTERFACE SIMPLE
 */
public class LoginFrame extends JFrame {
    
    private JTextField loginField;
    private JPasswordField passwordField;
    private JComboBox<String> typeCombo;
    private JButton loginButton;
    private AuthService authService;
    
    public LoginFrame() {
        authService = new AuthService();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Connexion - Gestion des Absences FST");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(6, 1, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        mainPanel.setBackground(new Color(245, 245, 250));
        
        // Titre avec style rétro
        JLabel titleLabel = new JLabel("╔════════════════════════════════╗", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        titleLabel.setForeground(new Color(60, 60, 120));
        mainPanel.add(titleLabel);
        
        JLabel titleLabel2 = new JLabel("║  GESTION DES ABSENCES - FST  ║", SwingConstants.CENTER);
        titleLabel2.setFont(new Font("Courier New", Font.BOLD, 18));
        titleLabel2.setForeground(new Color(60, 60, 120));
        
        JLabel titleLabel3 = new JLabel("╚════════════════════════════════╝", SwingConstants.CENTER);
        titleLabel3.setFont(new Font("Courier New", Font.BOLD, 14));
        titleLabel3.setForeground(new Color(60, 60, 120));
        
        JPanel titlePanel = new JPanel(new GridLayout(3, 1));
        titlePanel.setBackground(new Color(245, 245, 250));
        titlePanel.add(titleLabel);
        titlePanel.add(titleLabel2);
        titlePanel.add(titleLabel3);
        mainPanel.add(titlePanel);
        
        // Login
        JPanel loginPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        loginPanel.setBackground(new Color(245, 245, 250));
        JLabel loginLabel = new JLabel("► Login:");
        loginLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        loginLabel.setForeground(new Color(60, 60, 120));
        loginPanel.add(loginLabel);
        loginField = new JTextField();
        loginField.setFont(new Font("Courier New", Font.PLAIN, 13));
        loginField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 150), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        loginPanel.add(loginField);
        mainPanel.add(loginPanel);
        
        // Password
        JPanel passwordPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        passwordPanel.setBackground(new Color(245, 245, 250));
        JLabel passwordLabel = new JLabel("► Mot de passe:");
        passwordLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        passwordLabel.setForeground(new Color(60, 60, 120));
        passwordPanel.add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Courier New", Font.PLAIN, 13));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 150), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        passwordPanel.add(passwordField);
        mainPanel.add(passwordPanel);
        
        // Type d'utilisateur
        JPanel typePanel = new JPanel(new GridLayout(1, 2, 10, 0));
        typePanel.setBackground(new Color(245, 245, 250));
        JLabel typeLabel = new JLabel("► Je suis:");
        typeLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        typeLabel.setForeground(new Color(60, 60, 120));
        typePanel.add(typeLabel);
        typeCombo = new JComboBox<>(new String[]{"Étudiant", "Enseignant", "Responsable"});
        typeCombo.setFont(new Font("Courier New", Font.PLAIN, 13));
        typeCombo.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 2));
        typePanel.add(typeCombo);
        mainPanel.add(typePanel);
        
        // Bouton connexion
        loginButton = new JButton("[ CONNEXION ]");
        loginButton.setFont(new Font("Courier New", Font.BOLD, 16));
        loginButton.setBackground(new Color(80, 80, 160));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 60, 120), 3),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> handleLogin());
        mainPanel.add(loginButton);
        
        add(mainPanel);
    }
    
    private void handleLogin() {
        String login = loginField.getText();
        String password = new String(passwordField.getPassword());
        String type = (String) typeCombo.getSelectedItem();
        
        if (login.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez remplir tous les champs!", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (type.equals("Enseignant")) {
            Enseignant enseignant = authService.loginEnseignant(login, password);
            if (enseignant != null) {
                JOptionPane.showMessageDialog(this, 
                    "Bienvenue " + enseignant.getNomComplet(), 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
                new MenuEnseignantFrame(enseignant).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Login ou mot de passe incorrect!", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else if (type.equals("Étudiant")) {
            Etudiant etudiant = authService.loginEtudiant(login, password);
            if (etudiant != null) {
                JOptionPane.showMessageDialog(this, 
                    "Bienvenue " + etudiant.getNomComplet(), 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
                new MenuEtudiantFrame(etudiant).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Login ou mot de passe incorrect!", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else if (type.equals("Responsable")) {
            Responsable responsable = authService.loginResponsable(login, password);
            if (responsable != null) {
                JOptionPane.showMessageDialog(this, 
                    "Bienvenue Admin " + responsable.getNomComplet(), 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
                new MenuResponsableFrame(responsable).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Login ou mot de passe incorrect!", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Type d'utilisateur inconnu", 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
