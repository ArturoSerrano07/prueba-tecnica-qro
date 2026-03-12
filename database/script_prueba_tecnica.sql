CREATE database prueba_tecnica;

USE prueba_tecnica;

CREATE TABLE cine(
    id_cine BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    ubicacion VARCHAR(255)
);
CREATE TABLE pelicula(
    id_pelicula BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(300),
    productora VARCHAR(150)
);
CREATE TABLE cine_pelicula(
    id_cine BIGINT NOT NULL,
    id_pelicula BIGINT NOT NULL,
    PRIMARY KEY (id_cine, id_pelicula),
    FOREIGN KEY (id_cine) REFERENCES cine(id_cine) ON DELETE CASCADE,
    FOREIGN KEY (id_pelicula) REFERENCES pelicula(id_pelicula) ON DELETE CASCADE
);


INSERT INTO pelicula (nombre, descripcion, productora) values
('DeadPool', 'Muy Divertida', 'Warner Bros'),
('Titanic', 'Muy Triste', 'Pictures movies'),
('Iron man 1', 'Muy Divertida', 'Marvel'),
('Capitan America', 'Muy Divertida', 'Marvel'),
('Avengers', 'Muy Divertida', 'Marvel');


INSERT INTO cine(nombre, ubicacion) VALUES
('Cinepolis Plaza Antara', 'Plaza Antara'),
('Cinemex Plaza Patio', 'Plaza Patio'),
('Cinepolis Plaza Corregidora', 'Plaza Corregidora');

INSERT INTO cine_pelicula (id_cine, id_pelicula) VALUES
(1,1),
(1,2),
(2,1),
(2,3),
(3,4),
(3,5);


