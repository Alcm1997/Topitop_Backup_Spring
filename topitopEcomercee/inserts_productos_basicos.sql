-- ==============================
-- SCRIPT DE INSERCIÓN: PRODUCTOS BÁSICOS
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Básicos"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Básicos',
        'Productos básicos para mujer - Colección esencial',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Básicos"
-- Nota: Asumiendo que la categoría "Básicos" obtiene id_categoria = 4 (después de los 3 existentes)
-- Si necesitas verificar el ID, ejecuta: SELECT id_categoria FROM categoria WHERE nombre = 'Básicos';
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Básicos'
        ),
        'Polos',
        'Polos básicos para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Básicos'
        ),
        'Shorts',
        'Shorts básicos para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Básicos'
        ),
        'Poleras',
        'Poleras básicas para mujer',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Producto 1: Polo
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Polos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Polo Cuello Camisa Mujer Leah Marron Roble',
        'Código: 3153645',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394681/3153645_1.jpg?v=638987556463000000',
        TRUE
    );
-- Productos 2-9: Shorts
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Beige Arena',
        'Código: 3153666',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394669/3153666_1.jpg?v=638987555206700000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Rosado Wood',
        'Código: 3153680',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394665/3153680_1.jpg?v=638987554786700000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Celeste',
        'Código: 3153694',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394660/3153694_1.jpg?v=638987554326100000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Acero',
        'Código: 3153687',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393395/3153687_1.jpg?v=638975706887170000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Verde Trellis',
        'Código: 3153673',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393399/3153673_1.jpg?v=638975707332800000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Marrón Claro',
        'Código: 3153701',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393391/3153701_1.jpg?v=638975706441270000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Grey Fit Poly Htr',
        'Código: 3146581',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394685/3146581_1.jpg?v=638987556886470000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Shorts'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Short Mujer Ariana Negro',
        'Código: 3146574',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393403/3146574_1.jpg?v=638975707762530000',
        TRUE
    );
-- Productos 10-11: Poleras
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Poleras'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Polera Mujer Serene Rosado Vintage',
        'Código: 3097273',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394700/3097272_1.jpg?v=638987558553970000',
        TRUE
    );
INSERT INTO productos (
        id_subcategoria,
        nombre,
        descripcion,
        precio,
        stock,
        imagen_url,
        activo
    )
VALUES (
        (
            SELECT id_subcategoria
            FROM subcategoria
            WHERE nombre = 'Poleras'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Básicos'
                )
        ),
        'Polera Mujer Serene Acero',
        'Código: 3100215',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393407/3100210_1.jpg?v=638975708184100000',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Básicos';