-- ==============================
-- SCRIPT POSTGRESQL: PRODUCTOS OUTLET
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Outlet"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Outlet',
        'Productos en oferta - Descuentos especiales hasta 60%',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Outlet"
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Casacas Mujer',
        'Casacas para mujer en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Camisas Hombre',
        'Camisas para hombre en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Jeans Outlet',
        'Jeans en oferta para hombre y mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Overoles Mujer',
        'Overoles para mujer en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Blusas Outlet',
        'Blusas para mujer en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Vestidos Niña Outlet',
        'Vestidos para niña en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Pantalones Outlet',
        'Pantalones en oferta',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Outlet'
        ),
        'Polos Hombre Outlet',
        'Polos para hombre en oferta',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Casacas Mujer (3 productos)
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
            WHERE nombre = 'Casacas Mujer'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Casaca Mujer Nico Azul Náutico',
        'Código: 3110999',
        75.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/386812/3110998_1.jpg?v=638870118197770000',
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
            WHERE nombre = 'Casacas Mujer'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Casaca Mujer Guinda',
        'Código: 3160411',
        71.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/391697/3160409_1.jpg?v=638951021035500000',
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
            WHERE nombre = 'Casacas Mujer'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Casaca Mujer Negro',
        'Código: 3160398',
        71.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/391691/3160395_1.jpg?v=638951020224400000',
        TRUE
    );
-- Camisas Hombre (2 productos)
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
            WHERE nombre = 'Camisas Hombre'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Camisa Hombre Erwin Total Bleach',
        'Código: 3172451',
        51.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394627/3172450_1.jpg?v=638987313813600000',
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
            WHERE nombre = 'Camisas Hombre'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Camisa Hombre Kurwen Total Dirty Green',
        'Código: 3164379',
        59.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/389794/3164380_1.jpg?v=638929672225530000',
        TRUE
    );
-- Jeans Outlet (2 productos)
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
            WHERE nombre = 'Jeans Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Jean Hombre Bruce Total Grafito',
        'Código: 3172420',
        67.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393939/3172418_1.jpg?v=638975768475730000',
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
            WHERE nombre = 'Jeans Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Jean Mujer Tayne Total Dirty Cristal',
        'Código: 3164885',
        71.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/389846/3164887_1.jpg?v=638929678174670000',
        TRUE
    );
-- Overoles Mujer (1 producto)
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
            WHERE nombre = 'Overoles Mujer'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Overol Mujer Elena Total Bleach',
        'Código: 3164792',
        67.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/391096/3164792_1.jpg?v=638949749100700000',
        TRUE
    );
-- Blusas Outlet (2 productos)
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
            WHERE nombre = 'Blusas Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Blusa Mujer Karla Azul Pacífico',
        'Código: 3159884',
        35.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/391733/3159884_1.jpg?v=638951117262600000',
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
            WHERE nombre = 'Blusas Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Blusa Mujer Italia Blanco Optico',
        'Código: 3134435',
        39.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/392967/3134435_1.jpg?v=638965884911970000',
        TRUE
    );
-- Vestidos Niña Outlet (1 producto)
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
            WHERE nombre = 'Vestidos Niña Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Vestido Niña Catalina Amarillo Pastel',
        'Código: 3157194',
        27.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395411/3157192_1.jpg?v=638987640656330000',
        TRUE
    );
-- Pantalones Outlet (2 productos)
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
            WHERE nombre = 'Pantalones Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Pantalón Mujer Estrella Beige Crema',
        'Código: 3148164',
        39.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396508/3148164_1.jpg?v=638993567650630000',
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
            WHERE nombre = 'Pantalones Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Pantalón Hombre Dorian Beige Arena',
        'Código: 3134459',
        55.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396752/3134457_1.jpg?v=638993789875530000',
        TRUE
    );
-- Polos Hombre Outlet (2 productos)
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
            WHERE nombre = 'Polos Hombre Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Polo Hombre Ronald Negro',
        'Código: 3147212',
        23.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/388091/3147213_2.jpg?v=638902017396400000',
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
            WHERE nombre = 'Polos Hombre Outlet'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Outlet'
                )
        ),
        'Polo Cuello Camisa Hombre Pako Beige Arena',
        'Código: 3141048',
        35.96,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/393527-500-auto?v=638975721780330000&width=500&height=auto&aspect=true',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Outlet';