package com.gestionabsences.ui;

import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Responsable;
import com.gestionabsences.service.AuthService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Fenetre de connexion - INTERFACE MODERNE avec SCROLL
 */
public class LoginFrame extends JFrame {
    
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color PRIMARY_DARK = new Color(55, 48, 163);
    private static final Color BG_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(209, 213, 219);
    
    private JTextField loginField;
    private JPasswordField passwordField;
    private JRadioButton etudiantRadio;
    private JRadioButton enseignantRadio;
    private JRadioButton responsableRadio;
    private JButton loginButton;
    private AuthService authService;
    
    public LoginFrame() {
        authService = new AuthService();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Connexion - Gestion des Absences FST");
        setSize(400, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel principal centre
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        
        // === HEADER ===
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new GridBagLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(400, 70));
        
        JPanel headerContent = new JPanel();
        headerContent.setLayout(new BoxLayout(headerContent, BoxLayout.Y_AXIS));
        headerContent.setOpaque(false);
        
        JLabel titleLabel = new JLabel("GESTION DES ABSENCES");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerContent.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("FST - Faculte des Sciences de Tunis");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitleLabel.setForeground(new Color(199, 210, 254));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerContent.add(subtitleLabel);
        
        headerPanel.add(headerContent);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // === FORMULAIRE CENTRE ===
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(BG_COLOR);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            new EmptyBorder(20, 30, 20, 30)
        ));
        formPanel.setPreferredSize(new Dimension(340, 350));
        
        // Titre
        JLabel formTitle = new JLabel("Connexion");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formTitle.setForeground(TEXT_PRIMARY);
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(formTitle);
        formPanel.add(Box.createVerticalStrut(15));
        
        // Login
        JLabel loginLabel = new JLabel("Identifiant :");
        loginLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginLabel.setForeground(TEXT_PRIMARY);
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginLabel);
        formPanel.add(Box.createVerticalStrut(5));
        
        loginField = new JTextField();
        loginField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginField.setMaximumSize(new Dimension(280, 32));
        loginField.setPreferredSize(new Dimension(280, 32));
        loginField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        loginField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginField);
        formPanel.add(Box.createVerticalStrut(10));
        
        // Password
        JLabel passwordLabel = new JLabel("Mot de passe :");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passwordLabel.setForeground(TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(passwordLabel);
        formPanel.add(Box.createVerticalStrut(5));
        
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        passwordField.setMaximumSize(new Dimension(280, 32));
        passwordField.setPreferredSize(new Dimension(280, 32));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(12));
        
        // Type selection
        JLabel typeLabel = new JLabel("Je suis un(e) :");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        typeLabel.setForeground(TEXT_PRIMARY);
        typeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(typeLabel);
        formPanel.add(Box.createVerticalStrut(8));
        
        // Radio buttons panel
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBackground(new Color(243, 244, 246));
        radioPanel.setBorder(new EmptyBorder(8, 15, 8, 15));
        radioPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        radioPanel.setMaximumSize(new Dimension(280, 80));
        
        ButtonGroup typeGroup = new ButtonGroup();
        
        etudiantRadio = new JRadioButton("Etudiant");
        etudiantRadio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        etudiantRadio.setBackground(new Color(243, 244, 246));
        etudiantRadio.setSelected(true);
        
        enseignantRadio = new JRadioButton("Enseignant");
        enseignantRadio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        enseignantRadio.setBackground(new Color(243, 244, 246));
        
        responsableRadio = new JRadioButton("Responsable (Admin)");
        responsableRadio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        responsableRadio.setBackground(new Color(243, 244, 246));
        
        typeGroup.add(etudiantRadio);
        typeGroup.add(enseignantRadio);
        typeGroup.add(responsableRadio);
        
        radioPanel.add(etudiantRadio);
        radioPanel.add(enseignantRadio);
        radioPanel.add(responsableRadio);
        
        formPanel.add(radioPanel);
        formPanel.add(Box.createVerticalStrut(15));
        
        // Bouton connexion
        loginButton = new JButton("SE CONNECTER");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(PRIMARY_COLOR);
        loginButton.setMaximumSize(new Dimension(280, 38));
        loginButton.setPreferredSize(new Dimension(280, 38));
        loginButton.setBorder(new EmptyBorder(10, 20, 10, 20));
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setOpaque(true);
        
        loginButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(PRIMARY_DARK);
            }
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(PRIMARY_COLOR);
            }
        });
        
        loginButton.addActionListener(e -> handleLogin());
        formPanel.add(loginButton);
        
        centerWrapper.add(formPanel);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(BG_COLOR);
        footerPanel.setPreferredSize(new Dimension(400, 30));
        
        JLabel footerLabel = new JLabel("2026 FST Tunis");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        footerLabel.setForeground(TEXT_SECONDARY);
        footerPanel.add(footerLabel);
        
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        getRootPane().setDefaultButton(loginButton);
    }
    
    private void handleLogin() {
        String login = loginField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (login.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs!", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String type = "Etudiant";
        if (enseignantRadio.isSelected()) type = "Enseignant";
        if (responsableRadio.isSelected()) type = "Responsable";
        
        switch (type) {
            case "Enseignant":
                Enseignant enseignant = authService.loginEnseignant(login, password);
                if (enseignant != null) {
                    JOptionPane.showMessageDialog(this, "Bienvenue Prof. " + enseignant.getNomComplet(), "Succes", JOptionPane.INFORMATION_MESSAGE);
                    this.dispose();
                    new MenuEnseignantFrame(enseignant).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Identifiant ou mot de passe incorrect!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                break;
                
            case "Etudiant":
                Etudiant etudiant = authService.loginEtudiant(login, password);
                if (etudiant != null) {
                    JOptionPane.showMessageDialog(this, "Bienvenue " + etudiant.getNomComplet(), "Succes", JOptionPane.INFORMATION_MESSAGE);
                    this.dispose();
                    new MenuEtudiantFrame(etudiant).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Identifiant ou mot de passe incorrect!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                break;
                
            case "Responsable":
                Responsable responsable = authService.loginResponsable(login, password);
                if (responsable != null) {
                    JOptionPane.showMessageDialog(this, "Bienvenue Admin " + responsable.getNomComplet(), "Succes", JOptionPane.INFORMATION_MESSAGE);
                    this.dispose();
                    new MenuResponsableFrame(responsable).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Identifiant ou mot de passe incorrect!", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                break;
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
