-- =============================================
-- Script d'insertion de données de test
-- Gestion des Absences des Étudiants
-- =============================================

-- =============================================
-- Insertion des Classes
-- =============================================
INSERT INTO Classe (libelle, niveau, filiere) VALUES
('L1-INFO-A', 'Licence 1', 'Informatique'),
('L1-INFO-B', 'Licence 1', 'Informatique'),
('L2-INFO-A', 'Licence 2', 'Informatique'),
('L3-INFO-A', 'Licence 3', 'Informatique'),
('M1-MIAGE', 'Master 1', 'MIAGE'),
('M2-MIAGE', 'Master 2', 'MIAGE');

-- =============================================
-- Insertion des Responsables
-- Note: Mot de passe = Numéro CIN (8 chiffres)
-- =============================================
INSERT INTO Responsable (nom, prenom, login, pwd, email) VALUES
('BEN SALEM', 'Ahmed', 'ahmed.bensalem', '08234567', 'ahmed.bensalem@fst.utm.tn'),
('TRABELSI', 'Fatma', 'fatma.trabelsi', '09876543', 'fatma.trabelsi@fst.utm.tn');

-- =============================================
-- Insertion des Enseignants
-- =============================================
INSERT INTO Enseignant (nom, prenom, login, pwd, email) VALUES
('GUESMI', 'Mohamed', 'mohamed.guesmi', '07123456', 'mohamed.guesmi@fst.utm.tn'),
('GHARBI', 'Sonia', 'sonia.gharbi', '08765432', 'sonia.gharbi@fst.utm.tn'),
('BOUAZIZ', 'Karim', 'karim.bouaziz', '09234567', 'karim.bouaziz@fst.utm.tn'),
('JEBALI', 'Leila', 'leila.jebali', '10987654', 'leila.jebali@fst.utm.tn'),
('KHEMIRI', 'Hichem', 'hichem.khemiri', '11456789', 'hichem.khemiri@fst.utm.tn');

-- =============================================
-- Insertion des Matières
-- =============================================
INSERT INTO Matiere (libelle, code, description) VALUES
('Programmation Java', 'JAVA101', 'Introduction à la programmation orientée objet avec Java'),
('Base de Données', 'BDD201', 'Conception et gestion de bases de données relationnelles'),
('Algorithmes et Structures de Données', 'ALGO101', 'Étude des algorithmes fondamentaux et structures de données'),
('Développement Web', 'WEB201', 'HTML, CSS, JavaScript et frameworks modernes'),
('Réseaux Informatiques', 'RES301', 'Architecture et protocoles réseaux'),
('Systèmes d\'exploitation', 'SYS201', 'Fonctionnement des systèmes d\'exploitation'),
('Génie Logiciel', 'GL301', 'Méthodes et outils pour le développement logiciel'),
('Intelligence Artificielle', 'IA401', 'Introduction à l\'IA et machine learning');

-- =============================================
-- Insertion des Étudiants
-- =============================================
-- Classe L1-INFO-A (id_classe = 1)
INSERT INTO Etudiant (nom, prenom, login, pwd, email, id_classe) VALUES
('BEN OTHMAN', 'Youssef', 'youssef.benothman', '12345678', 'youssef.benothman@etudiant-fst.utm.tn', 1),
('MEJRI', 'Salma', 'salma.mejri', '13456789', 'salma.mejri@etudiant-fst.utm.tn', 1),
('DHOUIB', 'Amine', 'amine.dhouib', '14567890', 'amine.dhouib@etudiant-fst.utm.tn', 1),
('TLILI', 'Nour', 'nour.tlili', '15678901', 'nour.tlili@etudiant-fst.utm.tn', 1),
('SLIMANI', 'Rami', 'rami.slimani', '10234567', 'rami.slimani@etudiant-fst.utm.tn', 1);

-- Classe L1-INFO-B (id_classe = 2)
INSERT INTO Etudiant (nom, prenom, login, pwd, email, id_classe) VALUES
('ZAIED', 'Mariem', 'mariem.zaied', '11345678', 'mariem.zaied@etudiant-fst.utm.tn', 2),
('KHELIFI', 'Aymen', 'aymen.khelifi', '12456789', 'aymen.khelifi@etudiant-fst.utm.tn', 2),
('OUESLATI', 'Rahma', 'rahma.oueslati', '13567890', 'rahma.oueslati@etudiant-fst.utm.tn', 2),
('NASRI', 'Bilel', 'bilel.nasri', '14678901', 'bilel.nasri@etudiant-fst.utm.tn', 2),
('HAMDI', 'Sarra', 'sarra.hamdi', '15789012', 'sarra.hamdi@etudiant-fst.utm.tn', 2);

-- Classe L2-INFO-A (id_classe = 3)
INSERT INTO Etudiant (nom, prenom, login, pwd, email, id_classe) VALUES
('ABIDI', 'Mehdi', 'mehdi.abidi', '10123456', 'mehdi.abidi@etudiant-fst.utm.tn', 3),
('JAMMALI', 'Wafa', 'wafa.jammali', '11234567', 'wafa.jammali@etudiant-fst.utm.tn', 3),
('BOURAOUI', 'Fares', 'fares.bouraoui', '12345678', 'fares.bouraoui@etudiant-fst.utm.tn', 3),
('SASSI', 'Olfa', 'olfa.sassi', '13456789', 'olfa.sassi@etudiant-fst.utm.tn', 3),
('MAHJOUB', 'Oussama', 'oussama.mahjoub', '14567890', 'oussama.mahjoub@etudiant-fst.utm.tn', 3);

-- Classe L3-INFO-A (id_classe = 4)
INSERT INTO Etudiant (nom, prenom, login, pwd, email, id_classe) VALUES
('SMIDA', 'Emna', 'emna.smida', '15678901', 'emna.smida@etudiant-fst.utm.tn', 4),
('LAABIDI', 'Anis', 'anis.laabidi', '10987654', 'anis.laabidi@etudiant-fst.utm.tn', 4),
('KRAIEM', 'Ines', 'ines.kraiem', '11876543', 'ines.kraiem@etudiant-fst.utm.tn', 4),
('MAALOUL', 'Zied', 'zied.maaloul', '12765432', 'zied.maaloul@etudiant-fst.utm.tn', 4),
('BOUZIDI', 'Amira', 'amira.bouzidi', '13654321', 'amira.bouzidi@etudiant-fst.utm.tn', 4);

-- =============================================
-- Correspondance Enseignant-Matière-Classe
-- =============================================
-- Enseignant 1 (GUESMI Mohamed) - Java
INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES
(1, 1, 1), -- Java pour L1-INFO-A
(1, 1, 2); -- Java pour L1-INFO-B

-- Enseignant 2 (GHARBI Sonia) - BDD
INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES
(2, 2, 1), -- BDD pour L1-INFO-A
(2, 2, 3); -- BDD pour L2-INFO-A

-- Enseignant 3 (BOUAZIZ Karim) - Algorithmes
INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES
(3, 3, 1), -- Algo pour L1-INFO-A
(3, 3, 2), -- Algo pour L1-INFO-B
(3, 3, 3); -- Algo pour L2-INFO-A

-- Enseignant 4 (JEBALI Leila) - Dev Web
INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES
(4, 4, 2), -- Web pour L1-INFO-B
(4, 4, 3), -- Web pour L2-INFO-A
(4, 4, 4); -- Web pour L3-INFO-A

-- Enseignant 5 (KHEMIRI Hichem) - Réseaux et Systèmes
INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES
(5, 5, 3), -- Réseaux pour L2-INFO-A
(5, 6, 3), -- Systèmes pour L2-INFO-A
(5, 5, 4); -- Réseaux pour L3-INFO-A

-- =============================================
-- Insertion des Absences (données de test)
-- =============================================

-- Absences pour la semaine du 2026-01-01
-- Étudiant 1 (ALAMI Hassan) - Plusieurs absences
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(1, 1, 1, 1, '2025-12-15', FALSE, NULL),
(1, 1, 1, 2, '2025-12-18', FALSE, NULL),
(1, 2, 2, 1, '2025-12-16', FALSE, NULL),
(1, 3, 3, 1, '2025-12-17', TRUE, 'Visite médicale'),
(1, 1, 1, 3, '2025-12-22', FALSE, NULL);

-- Étudiant 2 (BENALI Fatima) - Quelques absences
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(2, 1, 1, 1, '2025-12-15', FALSE, NULL),
(2, 2, 2, 2, '2025-12-19', TRUE, 'Certificat médical');

-- Étudiant 3 (CHAKIR Mohammed) - Absentéiste
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(3, 1, 1, 1, '2025-12-15', FALSE, NULL),
(3, 1, 1, 2, '2025-12-18', FALSE, NULL),
(3, 1, 1, 3, '2025-12-22', FALSE, NULL),
(3, 2, 2, 1, '2025-12-16', FALSE, NULL),
(3, 2, 2, 2, '2025-12-19', FALSE, NULL),
(3, 3, 3, 1, '2025-12-17', FALSE, NULL);

-- Étudiant 5 (ELAROUI Youssef)
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(5, 2, 2, 1, '2025-12-16', FALSE, NULL);

-- Classe L1-INFO-B
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(6, 1, 1, 1, '2025-12-15', TRUE, 'Problème de transport'),
(7, 1, 1, 1, '2025-12-15', FALSE, NULL),
(8, 1, 1, 2, '2025-12-18', FALSE, NULL);

-- Classe L2-INFO-A
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(11, 2, 2, 1, '2025-12-16', FALSE, NULL),
(12, 3, 3, 1, '2025-12-17', FALSE, NULL),
(13, 4, 4, 1, '2025-12-20', TRUE, 'Raison familiale'),
(11, 3, 3, 2, '2025-12-19', FALSE, NULL);

-- Absences récentes (décembre 2025)
INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date, justifiee, motif) VALUES
(1, 1, 1, 4, '2025-12-29', FALSE, NULL),
(3, 1, 1, 4, '2025-12-29', FALSE, NULL),
(7, 1, 1, 3, '2025-12-28', FALSE, NULL),
(11, 2, 2, 3, '2025-12-30', FALSE, NULL);

-- =============================================
-- Vérification des données insérées
-- =============================================
-- SELECT COUNT(*) as nb_classes FROM Classe;
-- SELECT COUNT(*) as nb_etudiants FROM Etudiant;
-- SELECT COUNT(*) as nb_enseignants FROM Enseignant;
-- SELECT COUNT(*) as nb_responsables FROM Responsable;
-- SELECT COUNT(*) as nb_matieres FROM Matiere;
-- SELECT COUNT(*) as nb_correspondances FROM Correspondance;
-- SELECT COUNT(*) as nb_absences FROM Absence;
