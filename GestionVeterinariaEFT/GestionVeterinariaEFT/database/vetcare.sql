CREATE DATABASE IF NOT EXISTS vetcare CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE vetcare;
CREATE TABLE IF NOT EXISTS tutor (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 rut VARCHAR(12) NOT NULL UNIQUE,
 nombre VARCHAR(100) NOT NULL,
 telefono VARCHAR(9) NOT NULL
);
CREATE TABLE IF NOT EXISTS mascota (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nombre VARCHAR(70) NOT NULL,
 especie VARCHAR(20) NOT NULL,
 raza VARCHAR(50) NOT NULL,
 edad INT NOT NULL,
 tutor_id BIGINT NOT NULL,
 CONSTRAINT uq_mascota_tutor UNIQUE(nombre,tutor_id),
 CONSTRAINT fk_mascota_tutor FOREIGN KEY(tutor_id) REFERENCES tutor(id)
);
CREATE TABLE IF NOT EXISTS atencion (
 codigo VARCHAR(9) PRIMARY KEY,
 tipo VARCHAR(20) NOT NULL,
 mascota_id BIGINT NOT NULL,
 fecha DATE NOT NULL,
 estado VARCHAR(20) NOT NULL DEFAULT 'AGENDADA',
 tarifa_extra DECIMAL(10,2) NOT NULL DEFAULT 0,
 motivo VARCHAR(100), peso DECIMAL(5,2), vacuna VARCHAR(60), dosis DECIMAL(5,2),
 CONSTRAINT fk_atencion_mascota FOREIGN KEY(mascota_id) REFERENCES mascota(id)
);

USE vetcare;
SHOW TABLES;

USE vetcare;
SELECT * FROM tutor;
SELECT * FROM mascota;
SELECT * FROM atencion;

USE vetcare;
SELECT * FROM tutor;
SELECT * FROM mascota;
SELECT * FROM atencion;