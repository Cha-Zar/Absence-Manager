package com.gestionabsences;

import com.gestionabsences.config.DatabaseConfig;
import com.gestionabsences.ui.LoginFrame;

import javax.swing.*;

/**
 * Classe principale de l'application
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Gestion des Absences - FST Tunis");
        System.out.println("===========================================\n");
        
        // Test de connexion
        DatabaseConfig dbConfig = DatabaseConfig.getInstance();
        
        if (dbConfig.testConnection()) {
            System.out.println("\n✓ Connexion à la base de données OK!");
            System.out.println("\nLancement de l'interface graphique...\n");
            
            // Lancer l'interface Swing
            SwingUtilities.invokeLater(() -> {
                new LoginFrame().setVisible(true);
            });
            
        } else {
            System.err.println("\n✗ Erreur de connexion à la base de données!");
            System.err.println("\nVérifiez:");
            System.err.println("1. MySQL est démarré");
            System.err.println("2. La base 'gestion_absences' existe");
            System.err.println("3. Les identifiants dans application.properties sont corrects");
        }
    }
}
