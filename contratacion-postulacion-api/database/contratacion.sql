CREATE DATABASE IF NOT EXISTS contratacion;
USE contratacion;

CREATE TABLE IF NOT EXISTS postulacion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    candidato_id BIGINT NOT NULL,
    vacante_id BIGINT NOT NULL,
    fecha_postulacion DATE NOT NULL,
    estado VARCHAR(50) NOT NULL
);
