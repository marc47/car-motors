
DROP DATABASE IF EXISTS car_motors;
CREATE DATABASE car_motors CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE car_motors;





CREATE TABLE repuesto_tipos (
	id INT AUTO_INCREMENT PRIMARY KEY, 
	nombre VARCHAR(100) UNIQUE NOT NULL
);


CREATE TABLE servicio_estados (
	id INT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE mantenimiento_tipos (
	id INT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
documento_identidad VARCHAR(20) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100) UNIQUE NOT NULL
    );
    
CREATE TABLE vehiculos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    placa VARCHAR(10) UNIQUE NOT NULL,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);

CREATE TABLE proveedores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    contacto VARCHAR(255)
);

CREATE TABLE lotes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) UNIQUE NOT NULL,
    repuesto_id INT NOT NULL,
    proveedor_id INT NOT NULL,
    cantidad INT NOT NULL,
    fecha_ingreso DATETIME NOT NULL,
    fecha_caducidad DATE NULL
);

CREATE TABLE repuestos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    repuesto_tipo_id INT,
    proveedor_id INT,
    precio_compra DECIMAL(10, 2),
    precio_venta DECIMAL(10, 2),
    cantidad_stock INT NOT NULL,
    stock_minimo INT NOT NULL,
    FOREIGN KEY (repuesto_tipo_id) REFERENCES repuesto_tipos(id),
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id)
);

-- Se agregó la tabla tecnicos
CREATE TABLE tecnicos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    documento_identidad VARCHAR(20) UNIQUE NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100) UNIQUE,
    especialidad VARCHAR(100),             -- Motor, Electrico, Frenos...
    fecha_ingreso DATE NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE   -- en lugar de borrar, se desactiva
);


CREATE TABLE servicios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vehiculos_id INT,
    mantenimiento_tipo_id INT,
    fecha_recepcion DATETIME NOT NULL,
    fecha_entrega DATETIME,
    descripcion_problema TEXT,
    costo_mano_obra DECIMAL(10, 2),
    estado_id INT,
    FOREIGN KEY (vehiculos_id) REFERENCES vehiculos(id),
    FOREIGN KEY (mantenimiento_tipo_id) REFERENCES mantenimiento_tipos(id),
    FOREIGN KEY (estado_id) REFERENCES servicio_estados(id)
);

CREATE TABLE servicios_repuestos ( -- Tabla de unión para la relación muchos-a-muchos
    servicios_id INT,
    repuestos_id INT,
    cantidad_usada INT NOT NULL,
    precio_unitario_venta DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (servicios_id, repuestos_id),
    FOREIGN KEY (servicios_id) REFERENCES servicios(id),
    FOREIGN KEY (repuestos_id) REFERENCES repuestos(id)
);

CREATE TABLE servicios_tecnicos (
    servicio_id INT,
    tecnico_id INT,
    horas_trabajadas DECIMAL(5, 2) NOT NULL DEFAULT 0,
    PRIMARY KEY (servicio_id, tecnico_id),
    FOREIGN KEY (servicio_id) REFERENCES servicios(id),
    FOREIGN KEY (tecnico_id) REFERENCES tecnicos(id),
    CHECK (horas_trabajadas >= 0)
);

CREATE TABLE facturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    servicios_id INT,
    fecha_emision DATETIME NOT NULL,
    total_repuestos DECIMAL(10, 2),
    total_mano_obra DECIMAL(10, 2),
    impuestos DECIMAL(10, 2),
    total_final DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (servicios_id) REFERENCES servicios(id)
);

