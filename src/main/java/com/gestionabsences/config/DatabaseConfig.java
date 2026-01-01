package com.gestionabsences.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Classe de configuration pour la connexion à la base de données
 */
public class DatabaseConfig {
    
    private static DatabaseConfig instance;
    private String url;
    private String username;
    private String password;
    private Properties properties;
    
    // Constructeur privé (Singleton)
    private DatabaseConfig() {
        loadProperties();
    }
    
    /**
     * Récupère l'instance unique de DatabaseConfig
     */
    public static synchronized DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }
    
    /**
     * Charge les propriétés depuis le fichier application.properties
     */
    private void loadProperties() {
        properties = new Properties();
        
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("application.properties")) {
            
            if (input == null) {
                System.err.println("Fichier application.properties introuvable!");
                // Configuration par défaut
                url = "jdbc:mysql://localhost:3306/gestion_absences?useSSL=false&serverTimezone=UTC";
                username = "root";
                password = "";
                return;
            }
            
            properties.load(input);
            url = properties.getProperty("db.url");
            username = properties.getProperty("db.username");
            password = properties.getProperty("db.password");
            
            System.out.println("Configuration chargée avec succès!");
            
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de la configuration: " + e.getMessage());
            // Configuration par défaut
            url = "jdbc:mysql://localhost:3306/gestion_absences?useSSL=false&serverTimezone=UTC";
            username = "root";
            password = "";
        }
    }
    
    /**
     * Crée et retourne une nouvelle connexion à la base de données
     * 
     * @return Connection object
     * @throws SQLException si la connexion échoue
     */
    public Connection getConnection() throws SQLException {
        try {
            // Charger le driver JDBC MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connexion à la base de données établie avec succès!");
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC MySQL introuvable!");
            System.err.println("Assurez-vous que mysql-connector-java est dans le classpath");
            throw new SQLException("Driver JDBC MySQL introuvable", e);
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la base de données: " + e.getMessage());
            System.err.println("URL: " + url);
            System.err.println("Username: " + username);
            throw e;
        }
    }
    
    /**
     * Teste la connexion à la base de données
     * 
     * @return true si la connexion réussit, false sinon
     */
    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("✓ Test de connexion réussi!");
            return true;
        } catch (SQLException e) {
            System.err.println("✗ Test de connexion échoué!");
            System.err.println("Erreur: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Ferme une connexion de manière sécurisée
     * 
     * @param connection la connexion à fermer
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connexion fermée.");
            } catch (SQLException e) {
                System.err.println("Erreur lors de la fermeture de la connexion: " + e.getMessage());
            }
        }
    }
    
    /**
     * Récupère une propriété de configuration
     * 
     * @param key la clé de la propriété
     * @return la valeur de la propriété ou null
     */
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    /**
     * Récupère une propriété avec une valeur par défaut
     * 
     * @param key la clé de la propriété
     * @param defaultValue la valeur par défaut
     * @return la valeur de la propriété ou la valeur par défaut
     */
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    // Getters
    public String getUrl() {
        return url;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
}
