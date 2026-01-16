package com.gestionabsences.ui;

import com.gestionabsences.dao.EtudiantDAO;
import com.gestionabsences.dao.EnseignantDAO;
import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.dao.MatiereDAO;
import com.gestionabsences.model.Responsable;
import com.gestionabsences.model.Etudiant;
import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Absence;
import com.gestionabsences.model.Matiere;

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
 * Menu Responsable - Interface Administration Moderne
 */
public class MenuResponsableFrame extends JFrame {
    
    // Couleurs du theme moderne
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color PRIMARY_DARK = new Color(55, 48, 163);
    private static final Color SECONDARY_COLOR = new Color(16, 185, 129);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color WARNING_COLOR = new Color(245, 158, 11);
    private static final Color BG_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    
    private Responsable responsable;
    private EtudiantDAO etudiantDAO;
    private EnseignantDAO enseignantDAO;
    private AbsenceDAO absenceDAO;
    private MatiereDAO matiereDAO;
    
    public MenuResponsableFrame(Responsable responsable) {
        this.responsable = responsable;
        this.etudiantDAO = new EtudiantDAO();
        this.enseignantDAO = new EnseignantDAO();
        this.absenceDAO = new AbsenceDAO();
        this.matiereDAO = new MatiereDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Administration - Gestion des Absences FST");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_COLOR);
        
        // === HEADER ===
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // === CONTENU CENTRAL ===
        JPanel contentPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Carte 1: Justifier Absences
        JPanel justifyCard = createActionCard(
            "JUSTIFIER ABSENCES",
            "Valider les justificatifs des etudiants",
            SECONDARY_COLOR,
            e -> showJustifyAbsences()
        );
        contentPanel.add(justifyCard);
        
        // Carte 2: Absences en attente
        JPanel pendingCard = createActionCard(
            "ABSENCES EN ATTENTE",
            "Voir les absences non justifiees",
            WARNING_COLOR,
            e -> showPendingAbsences()
        );
        contentPanel.add(pendingCard);
        
        // Carte 3: Statistiques
        JPanel statsCard = createActionCard(
            "STATISTIQUES",
            "Vue globale des absences",
            PRIMARY_COLOR,
            e -> showGlobalStats()
        );
        contentPanel.add(statsCard);
        
        // Carte 4: Etudiants
        JPanel studentsCard = createActionCard(
            "ETUDIANTS",
            "Liste de tous les etudiants",
            new Color(59, 130, 246),
            e -> showAllStudents()
        );
        contentPanel.add(studentsCard);
        
        // Carte 5: Enseignants
        JPanel teachersCard = createActionCard(
            "ENSEIGNANTS",
            "Liste de tous les enseignants",
            new Color(139, 92, 246),
            e -> showAllTeachers()
        );
        contentPanel.add(teachersCard);
        
        // Carte 6: Top absences
        JPanel topCard = createActionCard(
            "TOP ABSENCES",
            "Etudiants les plus absents",
            DANGER_COLOR,
            e -> showTopAbsences()
        );
        contentPanel.add(topCard);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // === FOOTER ===
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(18, 30, 18, 30));
        
        // Titre
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setOpaque(false);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("PANNEAU D'ADMINISTRATION");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Gestion des Absences - FST Tunis");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(199, 210, 254));
        titlePanel.add(subtitleLabel);
        
        leftPanel.add(titlePanel);
        header.add(leftPanel, BorderLayout.WEST);
        
        // Info utilisateur
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("Admin: " + responsable.getNomComplet());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userLabel.setForeground(Color.WHITE);
        rightPanel.add(userLabel);
        
        header.add(rightPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createActionCard(String title, String description, Color color, java.awt.event.ActionListener action) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createLineBorder(new Color(229, 231, 235), 1));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Barre de couleur
        JPanel colorBar = new JPanel();
        colorBar.setBackground(color);
        colorBar.setPreferredSize(new Dimension(0, 4));
        card.add(colorBar, BorderLayout.NORTH);
        
        // Contenu
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(CARD_COLOR);
        content.setBorder(new EmptyBorder(18, 18, 18, 18));
        
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLbl.setForeground(TEXT_PRIMARY);
        titleLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(titleLbl);
        
        content.add(Box.createVerticalStrut(6));
        
        JLabel descLbl = new JLabel("<html>" + description + "</html>");
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        descLbl.setForeground(TEXT_SECONDARY);
        descLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(descLbl);
        
        content.add(Box.createVerticalGlue());
        content.add(Box.createVerticalStrut(12));
        
        // Bouton
        JButton btn = new JButton("Ouvrir");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setForeground(color);
        btn.setBackground(CARD_COLOR);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            new EmptyBorder(6, 14, 6, 14)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addActionListener(action);
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(color);
                btn.setForeground(Color.WHITE);
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(CARD_COLOR);
                btn.setForeground(color);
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
        
        JLabel copyright = new JLabel("2026 FST Tunis - Administration");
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
    
    private void showJustifyAbsences() {
        try {
            // Recuperer les absences non justifiees
            List<Etudiant> etudiants = etudiantDAO.findAll();
            java.util.ArrayList<Absence> nonJustifiees = new java.util.ArrayList<>();
            
            for (Etudiant e : etudiants) {
                List<Absence> absences = absenceDAO.findAbsencesNonJustifiees(e.getIdEtudiant());
                nonJustifiees.addAll(absences);
            }
            
            if (nonJustifiees.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Aucune absence a justifier!", 
                    "Information", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            JDialog dialog = new JDialog(this, "Justifier les absences", true);
            dialog.setSize(800, 500);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(SECONDARY_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Absences non justifiees");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel countLabel = new JLabel(nonJustifiees.size() + " en attente");
            countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            countLabel.setForeground(new Color(167, 243, 208));
            header.add(countLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Tableau
            String[] columns = {"ID", "Etudiant", "Date", "Matiere", "Action"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 4;
                }
            };
            
            for (Absence a : nonJustifiees) {
                Etudiant e = etudiantDAO.findById(a.getIdEtudiant());
                String matiereNom = "N/A";
                try {
                    Matiere m = matiereDAO.findById(a.getIdMatiere());
                    if (m != null) matiereNom = m.getLibelle();
                } catch (SQLException ignored) {}
                
                model.addRow(new Object[]{
                    a.getIdAbsence(),
                    e != null ? e.getNomComplet() : "Inconnu",
                    a.getDate().toString(),
                    matiereNom,
                    "Justifier"
                });
            }
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(40);
            table.setShowGrid(false);
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 40));
            
            // Bouton dans la colonne Action
            table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
            table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox(), dialog, model, absenceDAO));
            
            // Cacher la colonne ID
            table.getColumnModel().getColumn(0).setMinWidth(0);
            table.getColumnModel().getColumn(0).setMaxWidth(0);
            
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            scrollPane.getViewport().setBackground(Color.WHITE);
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
            // Bouton fermer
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
    
    // Renderer pour le bouton
    class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setFont(new Font("Segoe UI", Font.BOLD, 11));
            setForeground(Color.WHITE);
            setBackground(SECONDARY_COLOR);
            setBorder(new EmptyBorder(5, 10, 5, 10));
        }
        
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }
    
    // Editor pour le bouton
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;
        private JDialog parentDialog;
        private DefaultTableModel tableModel;
        private AbsenceDAO dao;
        private int currentRow;
        
        public ButtonEditor(JCheckBox checkBox, JDialog dialog, DefaultTableModel model, AbsenceDAO absenceDAO) {
            super(checkBox);
            this.parentDialog = dialog;
            this.tableModel = model;
            this.dao = absenceDAO;
            
            button = new JButton();
            button.setOpaque(true);
            button.setFont(new Font("Segoe UI", Font.BOLD, 11));
            button.setForeground(Color.WHITE);
            button.setBackground(SECONDARY_COLOR);
            button.setBorder(new EmptyBorder(5, 10, 5, 10));
            
            button.addActionListener(e -> fireEditingStopped());
        }
        
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            currentRow = row;
            return button;
        }
        
        public Object getCellEditorValue() {
            if (isPushed) {
                // Recuperer l'ID de l'absence
                int idAbsence = (int) tableModel.getValueAt(currentRow, 0);
                
                // Demander le motif
                String motif = JOptionPane.showInputDialog(parentDialog, 
                    "Entrez le motif de justification:", 
                    "Justifier l'absence",
                    JOptionPane.QUESTION_MESSAGE);
                
                if (motif != null && !motif.trim().isEmpty()) {
                    try {
                        dao.justifierAbsence(idAbsence, motif);
                        tableModel.removeRow(currentRow);
                        JOptionPane.showMessageDialog(parentDialog, 
                            "Absence justifiee avec succes!", 
                            "Succes", 
                            JOptionPane.INFORMATION_MESSAGE);
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(parentDialog, 
                            "Erreur: " + ex.getMessage(), 
                            "Erreur", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
            isPushed = false;
            return label;
        }
        
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }
    
    private void showPendingAbsences() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            JDialog dialog = new JDialog(this, "Absences non justifiees", true);
            dialog.setSize(700, 450);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel();
            header.setBackground(WARNING_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Absences en attente de justification");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Tableau
            String[] columns = {"Etudiant", "Email", "Nb Absences Non Justifiees"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            for (Etudiant e : etudiants) {
                int count = absenceDAO.countAbsencesNonJustifiees(e.getIdEtudiant());
                if (count > 0) {
                    model.addRow(new Object[]{
                        e.getNomComplet(),
                        e.getEmail(),
                        count
                    });
                }
            }
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(35);
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 40));
            
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
            
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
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
    
    private void showGlobalStats() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            int totalAbsences = 0;
            int totalNonJustifiees = 0;
            
            for (Etudiant e : etudiants) {
                List<Absence> absences = absenceDAO.findByEtudiant(e.getIdEtudiant());
                totalAbsences += absences.size();
                for (Absence a : absences) {
                    if (!a.isJustifiee()) {
                        totalNonJustifiees++;
                    }
                }
            }
            
            int totalEnseignants = enseignantDAO.findAll().size();
            double tauxJustification = totalAbsences > 0 ? 
                ((totalAbsences - totalNonJustifiees) * 100.0 / totalAbsences) : 100;
            
            JDialog dialog = new JDialog(this, "Statistiques Globales", true);
            dialog.setSize(400, 350);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            JPanel header = new JPanel();
            header.setBackground(PRIMARY_COLOR);
            header.setBorder(new EmptyBorder(18, 20, 18, 20));
            
            JLabel headerTitle = new JLabel("Statistiques Globales");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            JPanel content = new JPanel();
            content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
            content.setBackground(CARD_COLOR);
            content.setBorder(new EmptyBorder(25, 30, 25, 30));
            
            content.add(createStatRow("Total Etudiants", String.valueOf(etudiants.size()), new Color(59, 130, 246)));
            content.add(Box.createVerticalStrut(10));
            content.add(createStatRow("Total Enseignants", String.valueOf(totalEnseignants), new Color(139, 92, 246)));
            content.add(Box.createVerticalStrut(10));
            content.add(createStatRow("Total Absences", String.valueOf(totalAbsences), TEXT_PRIMARY));
            content.add(Box.createVerticalStrut(10));
            content.add(createStatRow("Non Justifiees", String.valueOf(totalNonJustifiees), DANGER_COLOR));
            content.add(Box.createVerticalStrut(10));
            content.add(createStatRow("Taux Justification", String.format("%.1f%%", tauxJustification), SECONDARY_COLOR));
            
            mainPanel.add(content, BorderLayout.CENTER);
            
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 0, 15, 0));
            
            JButton closeBtn = new JButton("Fermer");
            closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            closeBtn.setForeground(Color.WHITE);
            closeBtn.setBackground(PRIMARY_COLOR);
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
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel labelLbl = new JLabel(label);
        labelLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelLbl.setForeground(TEXT_SECONDARY);
        row.add(labelLbl, BorderLayout.WEST);
        
        JLabel valueLbl = new JLabel(value);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        valueLbl.setForeground(valueColor);
        row.add(valueLbl, BorderLayout.EAST);
        
        return row;
    }
    
    private void showAllStudents() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            JDialog dialog = new JDialog(this, "Liste des Etudiants", true);
            dialog.setSize(650, 450);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(new Color(59, 130, 246));
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Liste des Etudiants");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel countLabel = new JLabel(etudiants.size() + " etudiant(s)");
            countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            countLabel.setForeground(new Color(191, 219, 254));
            header.add(countLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            String[] columns = {"ID", "Nom Complet", "Email", "Classe"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            for (Etudiant e : etudiants) {
                model.addRow(new Object[]{
                    e.getIdEtudiant(),
                    e.getNomComplet(),
                    e.getEmail(),
                    "Classe " + e.getIdClasse()
                });
            }
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(32);
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 38));
            
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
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
    
    private void showAllTeachers() {
        try {
            List<Enseignant> enseignants = enseignantDAO.findAll();
            
            JDialog dialog = new JDialog(this, "Liste des Enseignants", true);
            dialog.setSize(600, 400);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(new Color(139, 92, 246));
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Liste des Enseignants");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel countLabel = new JLabel(enseignants.size() + " enseignant(s)");
            countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            countLabel.setForeground(new Color(221, 214, 254));
            header.add(countLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            String[] columns = {"ID", "Nom Complet", "Email"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            for (Enseignant e : enseignants) {
                model.addRow(new Object[]{
                    e.getIdEnseignant(),
                    e.getNomComplet(),
                    e.getEmail()
                });
            }
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(32);
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 38));
            
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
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
    
    private void showTopAbsences() {
        try {
            List<Etudiant> etudiants = etudiantDAO.findAll();
            
            java.util.Map<Etudiant, Integer> absenceCount = new java.util.HashMap<>();
            for (Etudiant e : etudiants) {
                int count = absenceDAO.countAbsencesNonJustifiees(e.getIdEtudiant());
                if (count > 0) {
                    absenceCount.put(e, count);
                }
            }
            
            JDialog dialog = new JDialog(this, "Top Absences", true);
            dialog.setSize(600, 400);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            JPanel header = new JPanel();
            header.setBackground(DANGER_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Etudiants avec le plus d'absences non justifiees");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            String[] columns = {"Rang", "Etudiant", "Email", "Nb Absences"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            absenceCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(10)
                .forEach(entry -> {
                    Etudiant e = entry.getKey();
                    model.addRow(new Object[]{
                        model.getRowCount() + 1,
                        e.getNomComplet(),
                        e.getEmail(),
                        entry.getValue()
                    });
                });
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(35);
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 38));
            
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    setHorizontalAlignment(JLabel.CENTER);
                    setForeground(DANGER_COLOR);
                    setFont(new Font("Segoe UI", Font.BOLD, 13));
                    return c;
                }
            });
            
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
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
}
