Base de datos 


-- 1️⃣ Crear base de datos
CREATE DATABASE IF NOT EXISTS proyecto;
USE proyecto;

-- 2️⃣ Tablas
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    provincia VARCHAR(50) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    cedula VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS ebais (
    id_ebais INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    provincia VARCHAR(50) NOT NULL,
    horario VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS vacunas (
    id_vacuna INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    descripcion TEXT,
    cantidad INT NOT NULL,
    id_ebais INT NOT NULL
);

-- 3️⃣ Usuario para Spring
CREATE USER IF NOT EXISTS 'usuario_prueba'@'%' IDENTIFIED BY 'Usuar1o_Clave.';

-- 4️⃣ Permisos (CRÍTICO)
GRANT ALL PRIVILEGES ON proyecto.* TO 'usuario_prueba'@'%';



INSERT INTO usuario 
(nombre, apellido, correo, contrasena, provincia, fecha_nacimiento, cedula)
VALUES
('Juan', 'Martínez', 'juan.martinez@email.com', '123456', 'San José', '1995-08-11', '207485530'),
('María', 'González', 'maria.gonzalez@email.com', 'abcdef', 'Alajuela', '1998-03-22', '109876543');


INSERT INTO ebais 
(nombre, direccion, provincia, horario)
VALUES
('EBÁIS Central', 'Avenida Central, San José', 'San José', 'Lunes a Viernes 7:00-16:00'),
('EBÁIS Norte', 'Barrio El Carmen, Alajuela', 'Alajuela', 'Lunes a Viernes 8:00-17:00');

INSERT INTO vacunas 
(nombre, tipo, descripcion, cantidad, id_ebais)
VALUES
('COVID-19', 'ARNm', 'Vacuna contra el COVID-19', 120, 1),
('Influenza', 'Viral inactivada', 'Vacuna contra la gripe estacional', 80, 2);
