-- ==============================
-- SCRIPT POSTGRESQL: PRODUCTOS DENIM
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Denim"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Denim',
        'Colección Denim - Jeans, faldas y tops de mezclilla',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Denim"
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Denim'
        ),
        'Faldas Short Denim',
        'Faldas short de mezclilla para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Denim'
        ),
        'Tops Denim',
        'Tops de mezclilla para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Denim'
        ),
        'Blusas Denim',
        'Blusas de mezclilla para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Denim'
        ),
        'Faldas Denim',
        'Faldas de mezclilla para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Denim'
        ),
        'Jeans',
        'Jeans para mujer',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Faldas Short Denim (2 productos)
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
            WHERE nombre = 'Faldas Short Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Falda Short Denim Mujer Maju Total Frost Bleach',
        'Código: 3180000',
        69.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/392224/3180001_1.jpg?v=638957318334470000',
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
            WHERE nombre = 'Faldas Short Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Falda Short Denim Mujer Maju Total Stone Melange',
        'Código: 3180004',
        69.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/392220/3180005_1.jpg?v=638957317903200000',
        TRUE
    );
-- Tops Denim (2 productos)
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
            WHERE nombre = 'Tops Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Top Denim Mujer Denise Total Dirty Green',
        'Código: 3171362',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/392208/3171363_1.jpg?v=638957316525000000',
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
            WHERE nombre = 'Tops Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Top Denim Mujer Denise Total Light Bleach',
        'Código: 3171355',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/392204/3171356_1.jpg?v=638957316053900000',
        TRUE
    );
-- Blusas Denim (1 producto)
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
            WHERE nombre = 'Blusas Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Blusa Mujer Cinthia Total Dirty Stone',
        'Código: 3176831',
        79.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393971/3176830_1.jpg?v=638975771919800000',
        TRUE
    );
-- Faldas Denim (2 productos)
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
            WHERE nombre = 'Faldas Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Falda Denim Mujer Zahori Cristal',
        'Código: 3173387',
        79.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393987/3173387_1.jpg?v=638975773706500000',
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
            WHERE nombre = 'Faldas Denim'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Falda Denim Mujer Zahori Total Sky',
        'Código: 3173365',
        79.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393991/3173365_.jpg?v=638975774134270000',
        TRUE
    );
-- Jeans (1 producto)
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
            WHERE nombre = 'Jeans'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Denim'
                )
        ),
        'Jean Mujer Tayra Total Bleach',
        'Código: 3173058',
        84.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393999/3173060_1.jpg?v=638975774999530000',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Denim';