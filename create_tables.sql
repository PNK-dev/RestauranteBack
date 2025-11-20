-- Script SQL para crear las tablas manualmente si no se crearon automáticamente
-- Ejecuta esto en MySQL Workbench o desde la línea de comandos

-- Crear la base de datos si no existe
CREATE DATABASE IF NOT EXISTS restaurante_db;
USE restaurante_db;

-- Tabla CLIENTE
CREATE TABLE IF NOT EXISTS cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    telefono VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla PLATO
CREATE TABLE IF NOT EXISTS plato (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    descripcion VARCHAR(500),
    precio DOUBLE NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla PEDIDO
CREATE TABLE IF NOT EXISTS pedido (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_mesa VARCHAR(255) NOT NULL,
    cliente_id BIGINT NOT NULL,
    plato_id BIGINT NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id) ON DELETE CASCADE,
    FOREIGN KEY (plato_id) REFERENCES plato(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Verificar que las tablas se crearon
SHOW TABLES;

-- Ver la estructura de las tablas
DESCRIBE cliente;
DESCRIBE plato;
DESCRIBE pedido;
