CREATE DATABASE tienda_topitop;
USE tienda_topitop;

-- ==============================
-- TABLA: Usuarios
-- ==============================
CREATE TABLE usuarios (
    id_usuario        INT AUTO_INCREMENT PRIMARY KEY,
    nombre            VARCHAR(100) NOT NULL,
    apellido          VARCHAR(100) NOT NULL,
    email             VARCHAR(150) UNIQUE NOT NULL,
    password_hash     VARCHAR(200) NOT NULL,
    telefono          VARCHAR(20),
    fecha_registro    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ==============================
-- TABLA: Direcciones del Usuario
-- ==============================
CREATE TABLE direcciones_usuario (
    id_direccion      INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario        INT NOT NULL,
    direccion         VARCHAR(255) NOT NULL,
    ciudad            VARCHAR(100) NOT NULL,
    departamento      VARCHAR(100) NOT NULL,
    referencia        VARCHAR(255),
    codigo_postal     VARCHAR(20),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

-- ==============================
-- TABLA: Categoría
-- ==============================
CREATE TABLE categoria (
    id_categoria      INT AUTO_INCREMENT PRIMARY KEY,
    nombre            VARCHAR(100) NOT NULL,
    descripcion       VARCHAR(255)
);

-- ==============================
-- TABLA: Subcategoría
-- ==============================
CREATE TABLE subcategoria (
    id_subcategoria   INT AUTO_INCREMENT PRIMARY KEY,
    id_categoria      INT NOT NULL,
    nombre            VARCHAR(100) NOT NULL,
    descripcion       VARCHAR(255),
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
);

-- ==============================
-- TABLA: Productos
-- ==============================
CREATE TABLE productos (
    id_producto       INT AUTO_INCREMENT PRIMARY KEY,
    id_subcategoria   INT NOT NULL,
    nombre            VARCHAR(150) NOT NULL,
    descripcion       VARCHAR(255),
    precio            DECIMAL(10,2) NOT NULL,
    stock             INT NOT NULL,
    imagen_url        VARCHAR(255),
    fecha_creacion    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_subcategoria) REFERENCES subcategoria(id_subcategoria)
);

-- ==============================
-- TABLA: Carrito
-- ==============================
CREATE TABLE carrito (
    id_carrito        INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario        INT NOT NULL,
    fecha_creacion    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

-- ==============================
-- TABLA: Carrito Detalle (productos agregados)
-- ==============================
CREATE TABLE carrito_detalle (
    id_detalle        INT AUTO_INCREMENT PRIMARY KEY,
    id_carrito        INT NOT NULL,
    id_producto       INT NOT NULL,
    cantidad          INT NOT NULL,
    precio_unitario   DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_carrito) REFERENCES carrito(id_carrito),
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);
