CREATE DATABASE IF NOT EXISTS packOrdi;
USE packOrdi;


CREATE TABLE marque (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(255)
);




CREATE TABLE modele (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(255),
    idMarque INT,
    reference VARCHAR(255),
    FOREIGN KEY (idMarque) REFERENCES marque(id)
);

CREATE TABLE ordinateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idModele INT,
    ram INT,
    disque INT,
    processor VARCHAR(255),
    FOREIGN KEY (idModele) REFERENCES modele(id)
);

CREATE TABLE ordi_etat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idOrdinateur INT,
    idEtat INT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    observation TEXT,
    FOREIGN KEY (idOrdinateur) REFERENCES ordinateur(id),
    FOREIGN KEY (idEtat) REFERENCES etat(id)
);


CREATE TABLE etat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(255)
);

CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(255) UNIQUE NOT NULL,
    mot_de_passe VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);



INSERT INTO etat (libelle) VALUES 
('En service'),
('En panne');   

INSERT INTO utilisateur (login, mot_de_passe, role) VALUES
('Jean', 'password', 'admin'),
('Rabe', 'password', 'user');
INSERT INTO utilisateur (login, mot_de_passe, role) VALUES
('Nomena', '12345', 'user');




SELECT id FROM modele;


ALTER TABLE ordi_etat
ADD COLUMN date_maj date TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

CREATE TABLE type_probleme(
id INT AUTO_INCREMENT PRIMARY KEY,
type VARCHAR(255) NOT NULL
);

INSERT INTO type_probleme(type) VALUES 
('Alimentation'),
('Disque dur'),
('Carte mere');


SELECT COUNT(d.idOrdinateur) AS nombre_ordi_fonctionnelle
FROM ordi_etat d
JOIN etat e ON d.idEtat = e.id
WHERE e.libelle = 'en service'
  AND d.date = '2026-07-30';

ALTER TABLE ordi_etat ADD COLUMN idTypeProbleme INT NULL;
ALTER TABLE ordi_etat ADD CONSTRAINT fk_type_probleme
    FOREIGN KEY (idTypeProbleme) REFERENCES type_probleme(id);

SELECT tp.type AS type_probleme, COUNT(*) AS nombre 
FROM ordi_etat d  
JOIN etat e ON d.idEtat = e.id 
JOIN type_probleme tp ON d.idTypeProbleme = tp.id
WHERE e.libelle = 'en panne' AND d.date = ?
GROUP BY tp.type

modele



marque
INSERT INTO marque (libelle) VALUES 
('Dell'),
('HP'),
('Lenovo'),
('Acer');  



INSERT INTO ordinateur (idModele,ram,disque,processor) VALUES
(1, 16, 512 ,"Intel Core i7"),
(2, 8,256,"Intel Core i7"),
(3,8,512,"Intel Core i5"),
(4,16,512,"Intel Core i9"),
(5,16,512,"Intel Core i5"),
(6,16,256,"Intel Core i7"),
(3,8,256,"Intel Core i9"),
(7,8,256,"Intel Core i7");

INSERT INTO modele (libelle, idMarque, reference) VALUES 
('Optiplex', 1, 'I123'),
('Prodesk', 2, 'P456'),
('ThinkCentre', 3, 'T789'),
('ProBook', 2, 'M012'),
('Latitude', 1, 'T789'),
('Precision', 1, 'M012'),
('Veriton', 4, 'M012');

INSERT INTO ordi_etat(idOrdinateur,idEtat,date,observation)VALUES
(1, 1 , '21/07/2026' , "Nety tsara"),
(1, 2 , '22/07/2026' , "tsy nadeha tampoka"),
(1, 1 , '23/07/2026' , "zay vo nety"),
(2, 1 , '22/07/2026' , "milamina"),
(2, 2 , '23/07/2026' , "tsy milamina"),
(3, 2 , '21/07/2026' , "tsy nandeha"),
(3, 1 , '22/07/2026' , "nandeha"),
(3, 2 , '23/07/2026' , "tsy nandeha"),
(4, 1 , '23/07/2026' , "tsy misy kianina"),
(5, 1 , '21/07/2026' , "mandeha tsara"),
(5, 2 , '23/07/2026' , "tsy hay hoe ahoana"),
(6, 2 , '23/07/2026' , "tsy mety velona mihitsy"),
(7, 1 , '21/07/2026' , "Nandeha"),
(7, 2 , '23/07/2026' , "Maty tampoka"),
(8, 1 , '23/07/2026' , "milamina tsara");

