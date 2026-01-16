package com.gestionabsences.ui;

import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.dao.MatiereDAO;
import com.gestionabsences.dao.EnseignantDAO;
import com.gestionabsences.model.Absence;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Matiere;
import com.gestionabsences.model.Enseignant;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;

/**
 * Menu Etudiant - INTERFACE MODERNE
 */
public class MenuEtudiantFrame extends JFrame {
    
    // Couleurs du theme moderne - Bleu
    private static final Color PRIMARY_COLOR = new Color(59, 130, 246);
    private static final Color PRIMARY_DARK = new Color(37, 99, 235);
    private static final Color SECONDARY_COLOR = new Color(16, 185, 129);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color WARNING_COLOR = new Color(245, 158, 11);
    private static final Color BG_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    
    private Etudiant etudiant;
    private AbsenceDAO absenceDAO;
    private MatiereDAO matiereDAO;
    private EnseignantDAO enseignantDAO;
    
    public MenuEtudiantFrame(Etudiant etudiant) {
        this.etudiant = etudiant;
        this.absenceDAO = new AbsenceDAO();
        this.matiereDAO = new MatiereDAO();
        this.enseignantDAO = new EnseignantDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Espace Etudiant - Gestion des Absences FST");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_COLOR);
        
        // === HEADER ===
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // === CONTENU CENTRAL ===
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Carte 1: Mes Absences
        JPanel absencesCard = createActionCard(
            "MES ABSENCES",
            "Consulter la liste de toutes mes absences",
            PRIMARY_COLOR,
            e -> afficherMesAbsences()
        );
        contentPanel.add(absencesCard);
        
        // Carte 2: Mes Statistiques
        JPanel statsCard = createActionCard(
            "MES STATISTIQUES",
            "Voir mon bilan d'absences",
            SECONDARY_COLOR,
            e -> afficherMesStats()
        );
        contentPanel.add(statsCard);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // === FOOTER ===
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Titre
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setOpaque(false);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("ESPACE ETUDIANT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Gestion des Absences - FST Tunis");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(191, 219, 254));
        titlePanel.add(subtitleLabel);
        
        leftPanel.add(titlePanel);
        header.add(leftPanel, BorderLayout.WEST);
        
        // Info utilisateur
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);
        
        JPanel userInfo = new JPanel();
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.setOpaque(false);
        
        JLabel userLabel = new JLabel(etudiant.getNomComplet());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userLabel.setForeground(Color.WHITE);
        userLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        userInfo.add(userLabel);
        
        JLabel emailLabel = new JLabel(etudiant.getEmail());
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        emailLabel.setForeground(new Color(191, 219, 254));
        emailLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        userInfo.add(emailLabel);
        
        rightPanel.add(userInfo);
        header.add(rightPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createActionCard(String title, String description, Color color, java.awt.event.ActionListener action) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createLineBorder(new Color(229, 231, 235), 1));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Barre de couleur en haut
        JPanel colorBar = new JPanel();
        colorBar.setBackground(color);
        colorBar.setPreferredSize(new Dimension(0, 5));
        card.add(colorBar, BorderLayout.NORTH);
        
        // Contenu central
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(CARD_COLOR);
        content.setBorder(new EmptyBorder(30, 25, 30, 25));
        
        // Titre
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLbl.setForeground(TEXT_PRIMARY);
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(titleLbl);
        
        content.add(Box.createVerticalStrut(12));
        
        // Description
        JLabel descLbl = new JLabel("<html><center>" + description + "</center></html>");
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLbl.setForeground(TEXT_SECONDARY);
        descLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLbl.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(descLbl);
        
        content.add(Box.createVerticalStrut(20));
        
        // Bouton
        JButton btn = new JButton("Acceder");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(10, 25, 10, 25));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(action);
        
        Color hoverColor = color.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        content.add(btn);
        card.add(content, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(243, 244, 246));
        footer.setBorder(new EmptyBorder(12, 30, 12, 30));
        
        JLabel copyright = new JLabel("2026 FST Tunis");
        copyright.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        copyright.setForeground(TEXT_SECONDARY);
        footer.add(copyright, BorderLayout.WEST);
        
        JButton logoutBtn = new JButton("Deconnexion");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(DANGER_COLOR);
        logoutBtn.setBorder(new EmptyBorder(8, 20, 8, 20));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        logoutBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                logoutBtn.setBackground(DANGER_COLOR.darker());
            }
            public void mouseExited(MouseEvent e) {
                logoutBtn.setBackground(DANGER_COLOR);
            }
        });
        
        logoutBtn.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        
        footer.add(logoutBtn, BorderLayout.EAST);
        
        return footer;
    }
    
    private void afficherMesAbsences() {
        try {
            List<Absence> absences = absenceDAO.findByEtudiant(etudiant.getIdEtudiant());
            
            JDialog dialog = new JDialog(this, "Mes Absences", true);
            dialog.setSize(700, 450);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(PRIMARY_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Liste de mes absences");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel countLabel = new JLabel(absences.size() + " absence(s)");
            countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            countLabel.setForeground(new Color(191, 219, 254));
            header.add(countLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            if (absences.isEmpty()) {
                JLabel emptyLabel = new JLabel("Aucune absence enregistree !");
                emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                emptyLabel.setForeground(SECONDARY_COLOR);
                emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
                mainPanel.add(emptyLabel, BorderLayout.CENTER);
            } else {
                String[] columns = {"Date", "Seance", "Matiere", "Enseignant", "Statut"};
                DefaultTableModel model = new DefaultTableModel(columns, 0) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };
                
                for (Absence a : absences) {
                    String matiereNom = "N/A";
                    String enseignantNom = "N/A";
                    try {
                        Matiere m = matiereDAO.findById(a.getIdMatiere());
                        if (m != null) matiereNom = m.getLibelle();
                        Enseignant ens = enseignantDAO.findById(a.getIdEnseignant());
                        if (ens != null) enseignantNom = ens.getNomComplet();
                    } catch (SQLException ignored) {}
                    
                    String statut = a.isJustifiee() ? "Justifiee" : "Non justifiee";
                    model.addRow(new Object[]{
                        a.getDate().toString(),
                        "Seance " + a.getNumSeance(),
                        matiereNom,
                        enseignantNom,
                        statut
                    });
                }
                
                JTable table = new JTable(model);
                table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                table.setRowHeight(35);
                table.setShowGrid(false);
                table.setIntercellSpacing(new Dimension(0, 0));
                table.setSelectionBackground(new Color(239, 246, 255));
                
                JTableHeader tableHeader = table.getTableHeader();
                tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
                tableHeader.setBackground(new Color(243, 244, 246));
                tableHeader.setPreferredSize(new Dimension(0, 40));
                
                DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                centerRenderer.setHorizontalAlignment(JLabel.CENTER);
                for (int i = 0; i < table.getColumnCount(); i++) {
                    table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                }
                
                table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable table, Object value,
                            boolean isSelected, boolean hasFocus, int row, int column) {
                        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                        setHorizontalAlignment(JLabel.CENTER);
                        String status = (String) value;
                        if (status.contains("Justifiee") && !status.contains("Non")) {
                            setForeground(SECONDARY_COLOR);
                        } else {
                            setForeground(DANGER_COLOR);
                        }
                        setBackground(isSelected ? new Color(239, 246, 255) : Color.WHITE);
                        return c;
                    }
                });
                
                JScrollPane scrollPane = new JScrollPane(table);
                scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
                scrollPane.getViewport().setBackground(Color.WHITE);
                
                mainPanel.add(scrollPane, BorderLayout.CENTER);
            }
            
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 15, 12, 15));
            
            JButton closeBtn = new JButton("Fermer");
            closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            closeBtn.setBorder(new EmptyBorder(8, 20, 8, 20));
            closeBtn.addActionListener(e -> dialog.dispose());
            buttonPanel.add(closeBtn);
            
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.add(mainPanel);
            dialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void afficherMesStats() {
        try {
            int totalAbsences = absenceDAO.findByEtudiant(etudiant.getIdEtudiant()).size();
            int absencesNonJustifiees = absenceDAO.countAbsencesNonJustifiees(etudiant.getIdEtudiant());
            int absencesJustifiees = totalAbsences - absencesNonJustifiees;
            double tauxJustification = totalAbsences > 0 ? (absencesJustifiees * 100.0 / totalAbsences) : 100;
            
            JDialog dialog = new JDialog(this, "Mes Statistiques", true);
            dialog.setSize(400, 350);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel();
            header.setBackground(SECONDARY_COLOR);
            header.setBorder(new EmptyBorder(20, 20, 20, 20));
            
            JLabel headerTitle = new JLabel("Mon Bilan d'Absences");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Contenu
            JPanel content = new JPanel();
            content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
            content.setBackground(CARD_COLOR);
            content.setBorder(new EmptyBorder(25, 30, 25, 30));
            
            content.add(createStatRow("Total absences", String.valueOf(totalAbsences), TEXT_PRIMARY));
            content.add(Box.createVerticalStrut(12));
            content.add(createStatRow("Justifiees", String.valueOf(absencesJustifiees), SECONDARY_COLOR));
            content.add(Box.createVerticalStrut(12));
            content.add(createStatRow("Non justifiees", String.valueOf(absencesNonJustifiees), DANGER_COLOR));
            content.add(Box.createVerticalStrut(20));
            
            // Barre de progression
            JPanel progressPanel = new JPanel(new BorderLayout(0, 6));
            progressPanel.setBackground(CARD_COLOR);
            progressPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            progressPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
            
            JLabel progressLabel = new JLabel("Taux de justification: " + String.format("%.1f%%", tauxJustification));
            progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            progressLabel.setForeground(TEXT_PRIMARY);
            progressPanel.add(progressLabel, BorderLayout.NORTH);
            
            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setValue((int) tauxJustification);
            progressBar.setStringPainted(false);
            progressBar.setPreferredSize(new Dimension(0, 10));
            progressBar.setForeground(tauxJustification >= 70 ? SECONDARY_COLOR : (tauxJustification >= 40 ? WARNING_COLOR : DANGER_COLOR));
            progressBar.setBackground(new Color(229, 231, 235));
            progressPanel.add(progressBar, BorderLayout.CENTER);
            
            content.add(progressPanel);
            content.add(Box.createVerticalStrut(20));
            
            // Message
            JLabel messageLabel;
            if (absencesNonJustifiees == 0) {
                messageLabel = new JLabel("Excellent ! Aucune absence non justifiee.");
                messageLabel.setForeground(SECONDARY_COLOR);
            } else if (absencesNonJustifiees < 3) {
                messageLabel = new JLabel("Bonne situation, continuez ainsi !");
                messageLabel.setForeground(PRIMARY_COLOR);
            } else {
                messageLabel = new JLabel("Attention : justifiez vos absences !");
                messageLabel.setForeground(DANGER_COLOR);
            }
            messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            messageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            content.add(messageLabel);
            
            mainPanel.add(content, BorderLayout.CENTER);
            
            // Bouton
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 0, 15, 0));
            
            JButton closeBtn = new JButton("Fermer");
            closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            closeBtn.setForeground(Color.WHITE);
            closeBtn.setBackground(SECONDARY_COLOR);
            closeBtn.setBorder(new EmptyBorder(10, 30, 10, 30));
            closeBtn.setFocusPainted(false);
            closeBtn.addActionListener(e -> dialog.dispose());
            buttonPanel.add(closeBtn);
            
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.add(mainPanel);
            dialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private JPanel createStatRow(String label, String value, Color valueColor) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(new Color(249, 250, 251));
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
            new EmptyBorder(12, 15, 12, 15)
        ));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel labelLbl = new JLabel(label);
        labelLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelLbl.setForeground(TEXT_SECONDARY);
        row.add(labelLbl, BorderLayout.WEST);
        
        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLbl.setForeground(valueColor);
        row.add(valueLbl, BorderLayout.EAST);
        
        return row;
    }
}
