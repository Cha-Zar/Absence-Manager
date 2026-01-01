-- =============================================
-- Script de création de la base de données
-- Gestion des Absences des Étudiants
-- =============================================

-- Suppression des tables si elles existent
DROP TABLE IF EXISTS Absence;
DROP TABLE IF EXISTS Correspondance;
DROP TABLE IF EXISTS Etudiant;
DROP TABLE IF EXISTS Enseignant;
DROP TABLE IF EXISTS Responsable;
DROP TABLE IF EXISTS Matiere;
DROP TABLE IF EXISTS Classe;

-- =============================================
-- Table: Classe
-- =============================================
CREATE TABLE Classe (
    id_classe INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(100) NOT NULL,
    niveau VARCHAR(50) NOT NULL,
    filiere VARCHAR(100) NOT NULL,
    UNIQUE KEY unique_classe (libelle, niveau, filiere)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Etudiant
-- =============================================
CREATE TABLE Etudiant (
    id_etudiant INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    pwd VARCHAR(255) NOT NULL,
    email VARCHAR(150),
    id_classe INT NOT NULL,
    FOREIGN KEY (id_classe) REFERENCES Classe(id_classe) ON DELETE CASCADE,
    INDEX idx_login (login),
    INDEX idx_classe (id_classe)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Enseignant
-- =============================================
CREATE TABLE Enseignant (
    id_enseignant INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    pwd VARCHAR(255) NOT NULL,
    email VARCHAR(150),
    INDEX idx_login (login)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Responsable
-- =============================================
CREATE TABLE Responsable (
    id_responsable INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    pwd VARCHAR(255) NOT NULL,
    email VARCHAR(150),
    INDEX idx_login (login)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Matiere
-- =============================================
CREATE TABLE Matiere (
    id_matiere INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(150) NOT NULL UNIQUE,
    code VARCHAR(20),
    description TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Correspondance
-- Relation Enseignant-Matiere-Classe
-- =============================================
CREATE TABLE Correspondance (
    id_correspondance INT PRIMARY KEY AUTO_INCREMENT,
    id_enseignant INT NOT NULL,
    id_matiere INT NOT NULL,
    id_classe INT NOT NULL,
    FOREIGN KEY (id_enseignant) REFERENCES Enseignant(id_enseignant) ON DELETE CASCADE,
    FOREIGN KEY (id_matiere) REFERENCES Matiere(id_matiere) ON DELETE CASCADE,
    FOREIGN KEY (id_classe) REFERENCES Classe(id_classe) ON DELETE CASCADE,
    UNIQUE KEY unique_correspondance (id_enseignant, id_matiere, id_classe),
    INDEX idx_enseignant (id_enseignant),
    INDEX idx_matiere (id_matiere),
    INDEX idx_classe (id_classe)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Table: Absence
-- =============================================
CREATE TABLE Absence (
    id_absence INT PRIMARY KEY AUTO_INCREMENT,
    id_etudiant INT NOT NULL,
    id_enseignant INT NOT NULL,
    id_matiere INT NOT NULL,
    numseance INT NOT NULL,
    date DATE NOT NULL,
    justifiee BOOLEAN DEFAULT FALSE,
    motif TEXT,
    date_enregistrement TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_etudiant) REFERENCES Etudiant(id_etudiant) ON DELETE CASCADE,
    FOREIGN KEY (id_enseignant) REFERENCES Enseignant(id_enseignant) ON DELETE CASCADE,
    FOREIGN KEY (id_matiere) REFERENCES Matiere(id_matiere) ON DELETE CASCADE,
    INDEX idx_etudiant (id_etudiant),
    INDEX idx_date (date),
    INDEX idx_justifiee (justifiee),
    INDEX idx_matiere (id_matiere)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Vues utiles pour les statistiques
-- =============================================

-- Vue: Absences par étudiant avec informations
CREATE OR REPLACE VIEW v_absences_etudiant AS
SELECT 
    a.id_absence,
    e.id_etudiant,
    e.nom AS etudiant_nom,
    e.prenom AS etudiant_prenom,
    c.libelle AS classe,
    c.niveau,
    c.filiere,
    m.libelle AS matiere,
    ens.nom AS enseignant_nom,
    ens.prenom AS enseignant_prenom,
    a.numseance,
    a.date,
    a.justifiee,
    a.motif
FROM Absence a
JOIN Etudiant e ON a.id_etudiant = e.id_etudiant
JOIN Classe c ON e.id_classe = c.id_classe
JOIN Matiere m ON a.id_matiere = m.id_matiere
JOIN Enseignant ens ON a.id_enseignant = ens.id_enseignant;

-- Vue: Statistiques par classe
CREATE OR REPLACE VIEW v_stats_classe AS
SELECT 
    c.id_classe,
    c.libelle,
    c.niveau,
    c.filiere,
    COUNT(DISTINCT e.id_etudiant) AS nb_etudiants,
    COUNT(a.id_absence) AS total_absences,
    SUM(CASE WHEN a.justifiee = FALSE THEN 1 ELSE 0 END) AS absences_non_justifiees
FROM Classe c
LEFT JOIN Etudiant e ON c.id_classe = e.id_classe
LEFT JOIN Absence a ON e.id_etudiant = a.id_etudiant
GROUP BY c.id_classe, c.libelle, c.niveau, c.filiere;

-- Vue: Étudiants absentéistes (plus de 3 absences non justifiées)
CREATE OR REPLACE VIEW v_etudiants_absenteistes AS
SELECT 
    e.id_etudiant,
    e.nom,
    e.prenom,
    e.email,
    c.libelle AS classe,
    COUNT(*) AS nb_absences_non_justifiees
FROM Etudiant e
JOIN Classe c ON e.id_classe = c.id_classe
JOIN Absence a ON e.id_etudiant = a.id_etudiant
WHERE a.justifiee = FALSE
GROUP BY e.id_etudiant, e.nom, e.prenom, e.email, c.libelle
HAVING COUNT(*) >= 3
ORDER BY nb_absences_non_justifiees DESC;
