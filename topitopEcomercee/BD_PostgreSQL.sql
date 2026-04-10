-- ==============================
-- SCRIPT POSTGRESQL PARA TIENDA TOPITOP
-- ==============================

-- TABLA: Usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario        SERIAL PRIMARY KEY,
    nombre            VARCHAR(100) NOT NULL,
    apellido          VARCHAR(100) NOT NULL,
    email             VARCHAR(150) UNIQUE NOT NULL,
    password_hash     VARCHAR(200) NOT NULL,
    telefono          VARCHAR(20),
    fecha_registro    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    activo            BOOLEAN DEFAULT TRUE NOT NULL
);

-- TABLA: Direcciones del Usuario
CREATE TABLE IF NOT EXISTS direcciones_usuario (
    id_direccion      SERIAL PRIMARY KEY,
    id_usuario        INT NOT NULL,
    direccion         VARCHAR(255) NOT NULL,
    ciudad            VARCHAR(100) NOT NULL,
    departamento      VARCHAR(100) NOT NULL,
    referencia        VARCHAR(255),
    codigo_postal     VARCHAR(20),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

-- TABLA: Categoría
CREATE TABLE IF NOT EXISTS categoria (
    id_categoria      SERIAL PRIMARY KEY,
    nombre            VARCHAR(100) NOT NULL,
    descripcion       VARCHAR(255),
    activo            BOOLEAN DEFAULT TRUE NOT NULL
);

-- TABLA: Subcategoría
CREATE TABLE IF NOT EXISTS subcategoria (
    id_subcategoria   SERIAL PRIMARY KEY,
    id_categoria      INT NOT NULL,
    nombre            VARCHAR(100) NOT NULL,
    descripcion       VARCHAR(255),
    activo            BOOLEAN DEFAULT TRUE NOT NULL,
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria) ON DELETE CASCADE
);

-- TABLA: Productos
CREATE TABLE IF NOT EXISTS productos (
    id_producto       SERIAL PRIMARY KEY,
    id_subcategoria   INT NOT NULL,
    nombre            VARCHAR(150) NOT NULL,
    descripcion       VARCHAR(255),
    precio            DECIMAL(10,2) NOT NULL,
    stock             INT NOT NULL,
    imagen_url        VARCHAR(255),
    fecha_creacion    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    activo            BOOLEAN DEFAULT TRUE NOT NULL,
    FOREIGN KEY (id_subcategoria) REFERENCES subcategoria(id_subcategoria) ON DELETE CASCADE
);

-- TABLA: Carrito
CREATE TABLE IF NOT EXISTS carrito (
    id_carrito        SERIAL PRIMARY KEY,
    id_usuario        INT NOT NULL,
    fecha_creacion    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

-- TABLA: Carrito Detalle (productos agregados)
CREATE TABLE IF NOT EXISTS carrito_detalle (
    id_detalle        SERIAL PRIMARY KEY,
    id_carrito        INT NOT NULL,
    id_producto       INT NOT NULL,
    cantidad          INT NOT NULL,
    precio_unitario   DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_carrito) REFERENCES carrito(id_carrito) ON DELETE CASCADE,
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto) ON DELETE CASCADE
);

-- Índices para mejorar el rendimiento
CREATE INDEX IF NOT EXISTS idx_direcciones_usuario ON direcciones_usuario(id_usuario);
CREATE INDEX IF NOT EXISTS idx_subcategoria_categoria ON subcategoria(id_categoria);
CREATE INDEX IF NOT EXISTS idx_productos_subcategoria ON productos(id_subcategoria);
CREATE INDEX IF NOT EXISTS idx_carrito_usuario ON carrito(id_usuario);
CREATE INDEX IF NOT EXISTS idx_carrito_detalle_carrito ON carrito_detalle(id_carrito);
CREATE INDEX IF NOT EXISTS idx_carrito_detalle_producto ON carrito_detalle(id_producto);

-- Datos de ejemplo para categorías
INSERT INTO categoria (nombre, descripcion) VALUES 
('Ropa', 'Ropa y accesorios'),
('Calzado', 'Zapatos y zapatillas'),
('Accesorios', 'Complementos y accesorios')
ON CONFLICT DO NOTHING;

-- Datos de ejemplo para subcategorías
INSERT INTO subcategoria (id_categoria, nombre, descripcion) VALUES 
(1, 'Polos', 'Polos para hombre y mujer'),
(1, 'Pantalones', 'Pantalones casuales y formales'),
(2, 'Zapatillas', 'Zapatillas deportivas'),
(2, 'Zapatos', 'Zapatos formales')
ON CONFLICT DO NOTHING;
