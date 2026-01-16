package com.gestionabsences.ui;

import com.gestionabsences.dao.AbsenceDAO;
import com.gestionabsences.dao.ClasseDAO;
import com.gestionabsences.dao.EtudiantDAO;
import com.gestionabsences.dao.MatiereDAO;
import com.gestionabsences.model.Absence;
import com.gestionabsences.model.Classe;
import com.gestionabsences.model.Enseignant;
import com.gestionabsences.model.Etudiant;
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
import java.time.LocalDate;
import java.util.List;

/**
 * Menu Enseignant - INTERFACE MODERNE
 */
public class MenuEnseignantFrame extends JFrame {
    
    // Couleurs du theme moderne - Vert
    private static final Color PRIMARY_COLOR = new Color(16, 185, 129);
    private static final Color PRIMARY_DARK = new Color(5, 150, 105);
    private static final Color SECONDARY_COLOR = new Color(59, 130, 246);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color WARNING_COLOR = new Color(245, 158, 11);
    private static final Color PURPLE_COLOR = new Color(139, 92, 246);
    private static final Color BG_COLOR = new Color(249, 250, 251);
    private static final Color CARD_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    
    private Enseignant enseignant;
    private ClasseDAO classeDAO;
    private EtudiantDAO etudiantDAO;
    private AbsenceDAO absenceDAO;
    private MatiereDAO matiereDAO;
    
    public MenuEnseignantFrame(Enseignant enseignant) {
        this.enseignant = enseignant;
        this.classeDAO = new ClasseDAO();
        this.etudiantDAO = new EtudiantDAO();
        this.absenceDAO = new AbsenceDAO();
        this.matiereDAO = new MatiereDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Espace Enseignant - Gestion des Absences FST");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_COLOR);
        
        // === HEADER ===
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // === CONTENU CENTRAL ===
        JPanel contentPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        // Carte 1: Marquer Absences
        JPanel markCard = createActionCard(
            "MARQUER ABSENCES",
            "Enregistrer les absences des etudiants",
            PRIMARY_COLOR,
            e -> marquerAbsences()
        );
        contentPanel.add(markCard);
        
        // Carte 2: Consulter Absences
        JPanel viewCard = createActionCard(
            "CONSULTER",
            "Voir la liste des absences",
            SECONDARY_COLOR,
            e -> consulterAbsences()
        );
        contentPanel.add(viewCard);
        
        // Carte 3: Statistiques
        JPanel statsCard = createActionCard(
            "STATISTIQUES",
            "Voir les stats par classe",
            PURPLE_COLOR,
            e -> afficherStats()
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
        
        JLabel titleLabel = new JLabel("ESPACE ENSEIGNANT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Gestion des Absences - FST Tunis");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(167, 243, 208));
        titlePanel.add(subtitleLabel);
        
        leftPanel.add(titlePanel);
        header.add(leftPanel, BorderLayout.WEST);
        
        // Info utilisateur
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);
        
        JPanel userInfo = new JPanel();
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.setOpaque(false);
        
        JLabel userLabel = new JLabel("Prof. " + enseignant.getNomComplet());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userLabel.setForeground(Color.WHITE);
        userLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        userInfo.add(userLabel);
        
        JLabel emailLabel = new JLabel(enseignant.getEmail());
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        emailLabel.setForeground(new Color(167, 243, 208));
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
        content.setBorder(new EmptyBorder(25, 20, 25, 20));
        
        // Titre
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLbl.setForeground(TEXT_PRIMARY);
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(titleLbl);
        
        content.add(Box.createVerticalStrut(10));
        
        // Description
        JLabel descLbl = new JLabel("<html><center>" + description + "</center></html>");
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        descLbl.setForeground(TEXT_SECONDARY);
        descLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLbl.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(descLbl);
        
        content.add(Box.createVerticalStrut(18));
        
        // Bouton
        JButton btn = new JButton("Acceder");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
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
    
    private void marquerAbsences() {
        try {
            JDialog setupDialog = new JDialog(this, "Configuration de la seance", true);
            setupDialog.setSize(400, 300);
            setupDialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel();
            header.setBackground(PRIMARY_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            JLabel headerTitle = new JLabel("Nouvelle seance d'absences");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Formulaire
            JPanel form = new JPanel();
            form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
            form.setBackground(CARD_COLOR);
            form.setBorder(new EmptyBorder(20, 25, 20, 25));
            
            // Selection classe
            JLabel classeLabel = new JLabel("Selectionnez une classe :");
            classeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            classeLabel.setForeground(TEXT_PRIMARY);
            classeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(classeLabel);
            form.add(Box.createVerticalStrut(6));
            
            List<Classe> classes = classeDAO.findAll();
            JComboBox<String> classeCombo = new JComboBox<>();
            for (Classe c : classes) {
                classeCombo.addItem(c.getIdClasse() + " - " + c.getLibelle());
            }
            classeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            classeCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
            classeCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(classeCombo);
            
            form.add(Box.createVerticalStrut(15));
            
            // Selection matiere
            JLabel matiereLabel = new JLabel("Selectionnez une matiere :");
            matiereLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            matiereLabel.setForeground(TEXT_PRIMARY);
            matiereLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(matiereLabel);
            form.add(Box.createVerticalStrut(6));
            
            List<Matiere> matieres = matiereDAO.findAll();
            JComboBox<String> matiereCombo = new JComboBox<>();
            for (Matiere m : matieres) {
                matiereCombo.addItem(m.getIdMatiere() + " - " + m.getLibelle());
            }
            matiereCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            matiereCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
            matiereCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(matiereCombo);
            
            form.add(Box.createVerticalStrut(15));
            
            // Numero de seance
            JLabel seanceLabel = new JLabel("Numero de seance :");
            seanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            seanceLabel.setForeground(TEXT_PRIMARY);
            seanceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(seanceLabel);
            form.add(Box.createVerticalStrut(6));
            
            JSpinner seanceSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
            seanceSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            seanceSpinner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
            seanceSpinner.setAlignmentX(Component.LEFT_ALIGNMENT);
            form.add(seanceSpinner);
            
            mainPanel.add(form, BorderLayout.CENTER);
            
            // Boutons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 15, 15, 15));
            
            JButton cancelBtn = new JButton("Annuler");
            cancelBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            cancelBtn.setBorder(new EmptyBorder(8, 15, 8, 15));
            cancelBtn.addActionListener(e -> setupDialog.dispose());
            buttonPanel.add(cancelBtn);
            
            JButton nextBtn = new JButton("Continuer");
            nextBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            nextBtn.setForeground(Color.WHITE);
            nextBtn.setBackground(PRIMARY_COLOR);
            nextBtn.setBorder(new EmptyBorder(8, 15, 8, 15));
            nextBtn.setFocusPainted(false);
            nextBtn.addActionListener(e -> {
                String selectedClasse = (String) classeCombo.getSelectedItem();
                String selectedMatiere = (String) matiereCombo.getSelectedItem();
                int numSeance = (int) seanceSpinner.getValue();
                
                int idClasse = Integer.parseInt(selectedClasse.split(" - ")[0]);
                int idMatiere = Integer.parseInt(selectedMatiere.split(" - ")[0]);
                
                setupDialog.dispose();
                showMarkAbsencesDialog(idClasse, idMatiere, numSeance);
            });
            buttonPanel.add(nextBtn);
            
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            setupDialog.add(mainPanel);
            setupDialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showMarkAbsencesDialog(int idClasse, int idMatiere, int numSeance) {
        try {
            List<Etudiant> etudiants = etudiantDAO.findByClasse(idClasse);
            Classe classe = classeDAO.findById(idClasse);
            
            JDialog dialog = new JDialog(this, "Marquer les absences", true);
            dialog.setSize(500, 450);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(PRIMARY_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel(classe.getLibelle() + " - Seance " + numSeance);
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel dateLabel = new JLabel(LocalDate.now().toString());
            dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            dateLabel.setForeground(new Color(167, 243, 208));
            header.add(dateLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Liste des etudiants
            JPanel listPanel = new JPanel();
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
            listPanel.setBackground(CARD_COLOR);
            listPanel.setBorder(new EmptyBorder(12, 15, 12, 15));
            
            JLabel instruction = new JLabel("Cochez les etudiants ABSENTS :");
            instruction.setFont(new Font("Segoe UI", Font.BOLD, 12));
            instruction.setForeground(TEXT_PRIMARY);
            instruction.setAlignmentX(Component.LEFT_ALIGNMENT);
            listPanel.add(instruction);
            listPanel.add(Box.createVerticalStrut(12));
            
            JCheckBox[] checkBoxes = new JCheckBox[etudiants.size()];
            for (int i = 0; i < etudiants.size(); i++) {
                Etudiant e = etudiants.get(i);
                checkBoxes[i] = new JCheckBox(e.getNomComplet());
                checkBoxes[i].setFont(new Font("Segoe UI", Font.PLAIN, 12));
                checkBoxes[i].setBackground(CARD_COLOR);
                checkBoxes[i].setForeground(TEXT_PRIMARY);
                checkBoxes[i].setAlignmentX(Component.LEFT_ALIGNMENT);
                checkBoxes[i].setBorder(new EmptyBorder(6, 3, 6, 3));
                listPanel.add(checkBoxes[i]);
            }
            
            JScrollPane scrollPane = new JScrollPane(listPanel);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
            // Boutons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 15, 15, 15));
            
            JButton cancelBtn = new JButton("Annuler");
            cancelBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            cancelBtn.setBorder(new EmptyBorder(8, 15, 8, 15));
            cancelBtn.addActionListener(e -> dialog.dispose());
            buttonPanel.add(cancelBtn);
            
            JButton saveBtn = new JButton("Enregistrer");
            saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            saveBtn.setForeground(Color.WHITE);
            saveBtn.setBackground(PRIMARY_COLOR);
            saveBtn.setBorder(new EmptyBorder(8, 15, 8, 15));
            saveBtn.setFocusPainted(false);
            saveBtn.addActionListener(e -> {
                int count = 0;
                for (int i = 0; i < checkBoxes.length; i++) {
                    if (checkBoxes[i].isSelected()) {
                        try {
                            Absence absence = new Absence(
                                etudiants.get(i).getIdEtudiant(),
                                enseignant.getIdEnseignant(),
                                idMatiere,
                                numSeance,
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
                dialog.dispose();
                JOptionPane.showMessageDialog(this, 
                    count + " absence(s) enregistree(s) avec succes!", 
                    "Succes", 
                    JOptionPane.INFORMATION_MESSAGE);
            });
            buttonPanel.add(saveBtn);
            
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.add(mainPanel);
            dialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void consulterAbsences() {
        try {
            List<Absence> absences = absenceDAO.findAll();
            
            JDialog dialog = new JDialog(this, "Toutes les absences", true);
            dialog.setSize(750, 480);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(SECONDARY_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Liste de toutes les absences");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle, BorderLayout.WEST);
            
            JLabel countLabel = new JLabel(absences.size() + " enregistrement(s)");
            countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            countLabel.setForeground(new Color(191, 219, 254));
            header.add(countLabel, BorderLayout.EAST);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Tableau
            String[] columns = {"Etudiant", "Date", "Seance", "Matiere", "Statut"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            for (Absence a : absences) {
                Etudiant e = etudiantDAO.findById(a.getIdEtudiant());
                String matiereNom = "N/A";
                try {
                    Matiere m = matiereDAO.findById(a.getIdMatiere());
                    if (m != null) matiereNom = m.getLibelle();
                } catch (SQLException ignored) {}
                
                String statut = a.isJustifiee() ? "Justifiee" : "Non justifiee";
                model.addRow(new Object[]{
                    e != null ? e.getNomComplet() : "Inconnu",
                    a.getDate().toString(),
                    "Seance " + a.getNumSeance(),
                    matiereNom,
                    statut
                });
            }
            
            JTable table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            table.setRowHeight(35);
            table.setShowGrid(false);
            table.setIntercellSpacing(new Dimension(0, 0));
            table.setSelectionBackground(new Color(236, 253, 245));
            
            JTableHeader tableHeader = table.getTableHeader();
            tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            tableHeader.setBackground(new Color(243, 244, 246));
            tableHeader.setPreferredSize(new Dimension(0, 40));
            
            table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    setHorizontalAlignment(JLabel.CENTER);
                    String status = (String) value;
                    if (status.contains("Justifiee") && !status.contains("Non")) {
                        setForeground(PRIMARY_COLOR);
                    } else {
                        setForeground(DANGER_COLOR);
                    }
                    setBackground(isSelected ? new Color(236, 253, 245) : Color.WHITE);
                    return c;
                }
            });
            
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
    
    private void afficherStats() {
        try {
            List<Classe> classes = classeDAO.findAll();
            
            JDialog dialog = new JDialog(this, "Statistiques par classe", true);
            dialog.setSize(500, 400);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(BG_COLOR);
            
            // Header
            JPanel header = new JPanel();
            header.setBackground(PURPLE_COLOR);
            header.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            JLabel headerTitle = new JLabel("Statistiques par classe");
            headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerTitle.setForeground(Color.WHITE);
            header.add(headerTitle);
            
            mainPanel.add(header, BorderLayout.NORTH);
            
            // Contenu
            JPanel content = new JPanel();
            content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
            content.setBackground(CARD_COLOR);
            content.setBorder(new EmptyBorder(15, 20, 15, 20));
            
            for (Classe c : classes) {
                List<Etudiant> etudiants = etudiantDAO.findByClasse(c.getIdClasse());
                int totalAbsences = 0;
                int nonJustifiees = 0;
                
                for (Etudiant e : etudiants) {
                    List<Absence> absences = absenceDAO.findByEtudiant(e.getIdEtudiant());
                    totalAbsences += absences.size();
                    for (Absence a : absences) {
                        if (!a.isJustifiee()) nonJustifiees++;
                    }
                }
                
                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(new Color(249, 250, 251));
                row.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                    new EmptyBorder(12, 15, 12, 15)
                ));
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
                row.setAlignmentX(Component.LEFT_ALIGNMENT);
                
                JLabel classLabel = new JLabel(c.getLibelle());
                classLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
                classLabel.setForeground(TEXT_PRIMARY);
                row.add(classLabel, BorderLayout.WEST);
                
                JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
                statsPanel.setOpaque(false);
                
                JLabel totalLabel = new JLabel(totalAbsences + " abs.");
                totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                totalLabel.setForeground(SECONDARY_COLOR);
                statsPanel.add(totalLabel);
                
                JLabel nonJustLabel = new JLabel(nonJustifiees + " non just.");
                nonJustLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                nonJustLabel.setForeground(nonJustifiees > 0 ? DANGER_COLOR : PRIMARY_COLOR);
                statsPanel.add(nonJustLabel);
                
                row.add(statsPanel, BorderLayout.EAST);
                
                content.add(row);
                content.add(Box.createVerticalStrut(8));
            }
            
            JScrollPane scrollPane = new JScrollPane(content);
            scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
            
            // Bouton
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setBackground(BG_COLOR);
            buttonPanel.setBorder(new EmptyBorder(12, 0, 15, 0));
            
            JButton closeBtn = new JButton("Fermer");
            closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            closeBtn.setForeground(Color.WHITE);
            closeBtn.setBackground(PURPLE_COLOR);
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
}
