-- ==============================
-- SCRIPT POSTGRESQL: PRODUCTOS MUJER
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Mujer"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Mujer',
        'Colección completa para mujer - Ropa casual y elegante',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Mujer"
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Vestidos',
        'Vestidos para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Blusas',
        'Blusas para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Faldas',
        'Faldas para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Tops',
        'Tops para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Pantalones',
        'Pantalones para mujer',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Mujer'
        ),
        'Polos',
        'Polos para mujer',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Vestidos (4 productos)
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
            WHERE nombre = 'Vestidos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Vestido Mujer Nao Coco',
        'Código: 3157129',
        69.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395692/3157129_1.jpg?v=638992593268930000',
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
            WHERE nombre = 'Vestidos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Vestido Mujer Makawi Azul Náutico',
        'Código: 3164067',
        79.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395704/3164068_1.jpg?v=638992594541770000',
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
            WHERE nombre = 'Vestidos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Vestido Mujer Niurka Blanco',
        'Código: 3154653',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395700/3154654_1.jpg?v=638992594124970000',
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
            WHERE nombre = 'Vestidos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Vestido Mujer Malba Rosado',
        'Código: 3155143',
        69.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395696/3155144_1.jpg?v=638992593706170000',
        TRUE
    );
-- Blusas (3 productos)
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
            WHERE nombre = 'Blusas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Blusa Mujer Nuria Rosemen',
        'Código: 3163983',
        49.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396769/3163984_1.jpg?v=638993791673270000',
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
            WHERE nombre = 'Blusas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Blusa Mujer Nelly Rosemen',
        'Código: 3154681',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395756/3154682_1.jpg?v=638992599956000000',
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
            WHERE nombre = 'Blusas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Blusa Mujer Margot Amarillo Maiz',
        'Código: 3155108',
        49.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395821/3155109_1.jpg?v=638992606854700000',
        TRUE
    );
-- Faldas (2 productos)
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
            WHERE nombre = 'Faldas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Falda Mujer Mely Medium Wash',
        'Código: 3140010',
        49.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395816/3140011_1.jpg?v=638992606411030000',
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
            WHERE nombre = 'Faldas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Falda Mujer Malibu Coco',
        'Código: 3154639',
        59.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395804/3154638_1.jpg?v=638992605178070000',
        TRUE
    );
-- Tops (3 productos)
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
            WHERE nombre = 'Tops'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Top Mujer Melissa Coco',
        'Código: 3154219',
        49.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395716/3154220_1.jpg?v=638992595811800000',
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
            WHERE nombre = 'Tops'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Top Mujer Mena Coco',
        'Código: 3154616',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395760/3154617_1.jpg?v=638992600378100000',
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
            WHERE nombre = 'Tops'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Top Mujer Megan Celeste',
        'Código: 3156163',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395712/3156164_1.jpg?v=638992595381300000',
        TRUE
    );
-- Pantalones (2 productos)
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
            WHERE nombre = 'Pantalones'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Pantalón Mujer Neo Celeste',
        'Código: 3155123',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395837/3155123_1.jpg?v=638992608563630000',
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
            WHERE nombre = 'Pantalones'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Mujer'
                )
        ),
        'Pantalón Mujer Fran Blanco',
        'Código: 3131929',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395841/3131930_1.jpg?v=638992609000970000',
        TRUE
    );
-- Polos (1 producto)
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
                    WHERE nombre = 'Mujer'
                )
        ),
        'Polo Mujer Katty Blanco Optico',
        'Código: 3132503',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395800/3132503_1.jpg?v=638992604754800000',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Mujer';