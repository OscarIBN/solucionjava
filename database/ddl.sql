-- Script DDL para la base de datos del miniblog
-- Base de datos: blog
-- Usuario: postgres
-- Contraseña: 123456789

-- Crear la base de datos (ejecutar como superusuario)
-- CREATE DATABASE blog;

-- Conectar a la base de datos blog
-- \c blog;

-- Eliminar tablas si existen (en orden inverso de dependencias)
DROP TABLE IF EXISTS publicacion CASCADE;
DROP TABLE IF EXISTS usuario_rol CASCADE;
DROP TABLE IF EXISTS persona CASCADE;
DROP TABLE IF EXISTS usuario CASCADE;
DROP TABLE IF EXISTS rol CASCADE;

-- Crear tabla Rol
CREATE TABLE rol (
    id BIGSERIAL PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL
);

-- Crear tabla Usuario
CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contraseña VARCHAR(255) NOT NULL,
    estado VARCHAR(20) NOT NULL
);

-- Crear tabla Persona
CREATE TABLE persona (
    id BIGSERIAL PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    sexo VARCHAR(10) NOT NULL,
    pais VARCHAR(50) NOT NULL,
    direccion VARCHAR(255),
    id_usuario BIGINT NOT NULL UNIQUE,
    CONSTRAINT fk_persona_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id) ON DELETE CASCADE
);

-- Crear tabla UsuarioRol (tabla intermedia para relación muchos a muchos)
CREATE TABLE usuario_rol (
    id BIGSERIAL PRIMARY KEY,
    id_rol BIGINT NOT NULL,
    id_usuario BIGINT NOT NULL,
    CONSTRAINT fk_usuario_rol_rol FOREIGN KEY (id_rol) REFERENCES rol(id) ON DELETE CASCADE,
    CONSTRAINT fk_usuario_rol_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id) ON DELETE CASCADE,
    CONSTRAINT uk_usuario_rol UNIQUE (id_rol, id_usuario)
);

-- Crear tabla Publicacion
CREATE TABLE publicacion (
    id BIGSERIAL PRIMARY KEY,
    id_persona BIGINT NOT NULL,
    cuerpo TEXT NOT NULL,
    CONSTRAINT fk_publicacion_persona FOREIGN KEY (id_persona) REFERENCES persona(id) ON DELETE CASCADE
);

-- Crear índices para mejorar el rendimiento
CREATE INDEX idx_persona_usuario ON persona(id_usuario);
CREATE INDEX idx_usuario_rol_rol ON usuario_rol(id_rol);
CREATE INDEX idx_usuario_rol_usuario ON usuario_rol(id_usuario);
CREATE INDEX idx_publicacion_persona ON publicacion(id_persona);

-- Insertar datos de ejemplo (opcional)
-- Insertar roles
INSERT INTO rol (tipo) VALUES ('Administrador');
INSERT INTO rol (tipo) VALUES ('Usuario');
INSERT INTO rol (tipo) VALUES ('Moderador');

-- Insertar usuarios de ejemplo
INSERT INTO usuario (usuario, contraseña, estado) VALUES ('admin', 'admin123', 'Activo');
INSERT INTO usuario (usuario, contraseña, estado) VALUES ('usuario1', 'user123', 'Activo');

-- Insertar personas de ejemplo
INSERT INTO persona (nombres, apellidos, sexo, pais, direccion, id_usuario) 
VALUES ('Juan', 'Pérez', 'Masculino', 'México', 'Calle Principal 123', 1);
INSERT INTO persona (nombres, apellidos, sexo, pais, direccion, id_usuario) 
VALUES ('María', 'González', 'Femenino', 'España', 'Avenida Central 456', 2);

-- Insertar relaciones usuario-rol
INSERT INTO usuario_rol (id_rol, id_usuario) VALUES (1, 1);
INSERT INTO usuario_rol (id_rol, id_usuario) VALUES (2, 2);

-- Insertar publicaciones de ejemplo
INSERT INTO publicacion (id_persona, cuerpo) 
VALUES (1, 'Esta es mi primera publicación en el miniblog.');
INSERT INTO publicacion (id_persona, cuerpo) 
VALUES (2, '¡Hola a todos! Bienvenidos al miniblog.');

