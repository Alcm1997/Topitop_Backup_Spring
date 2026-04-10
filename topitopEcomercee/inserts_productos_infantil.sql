-- ==============================
-- SCRIPT POSTGRESQL: PRODUCTOS INFANTIL
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Infantil"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Infantil',
        'Colección para niños y niñas - Ropa infantil',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Infantil"
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Vestidos Niña',
        'Vestidos para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Overoles',
        'Overoles para niños y niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Chalecos',
        'Chalecos para niños y niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Tops Niña',
        'Tops y blusas para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Faldas Niña',
        'Faldas para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Shorts Niña',
        'Shorts para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Polos Niña',
        'Polos para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Pantalones Niña',
        'Pantalones para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Jeans Niña',
        'Jeans para niñas',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Infantil'
        ),
        'Ropa Interior Niño',
        'Ropa interior para niños',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Vestidos Niña (1 producto)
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
            WHERE nombre = 'Vestidos Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Vestido Niña Tulia Blanco',
        'Código: 3162980',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395262/3162982_1.jpg?v=638987625512070000',
        TRUE
    );
-- Overoles (1 producto)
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
            WHERE nombre = 'Overoles'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Overol Niña Neri Azul Atlántico',
        'Código: 3148078',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395298/3148080_1.jpg?v=638987628932430000',
        TRUE
    );
-- Chalecos (1 producto)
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
            WHERE nombre = 'Chalecos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Chaleco Niña Nelsi Blanco',
        'Código: 3142756',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395301/3142758_1.jpg?v=638987629322130000',
        TRUE
    );
-- Tops Niña (2 productos)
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
            WHERE nombre = 'Tops Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Top Niña Natasha Blanco',
        'Código: 3133473',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395274/3133475_1.jpg?v=638987626870400000',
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
            WHERE nombre = 'Tops Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Top Niña Amelia Crema Pastel',
        'Código: 3153560',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395270/3153562_1.jpg?v=638987626444700000',
        TRUE
    );
-- Faldas Niña (1 producto)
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
            WHERE nombre = 'Faldas Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Falda Niña Luna Blanco',
        'Código: 3136453',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395305/3136455_1.jpg?v=638987629731070000',
        TRUE
    );
-- Shorts Niña (2 productos)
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
            WHERE nombre = 'Shorts Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Short Niña Victoria Crema Pastel',
        'Código: 3153586',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395278/3153588_1.jpg?v=638987627287170000',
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
            WHERE nombre = 'Shorts Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Short Niña Mafalda Light Wash',
        'Código: 3143724',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395286/3143726_1.jpg?v=638987627825570000',
        TRUE
    );
-- Polos Niña (3 productos)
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
            WHERE nombre = 'Polos Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Polo Niña Karla Coco',
        'Código: 3123341',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395290/3146861_1.jpg?v=638987628091100000',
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
            WHERE nombre = 'Polos Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Polo Niña Roxi Coral New',
        'Código: 3146859',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395290/3146861_1.jpg?v=638987628091100000',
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
            WHERE nombre = 'Polos Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Polo Niña Belinda Blanco',
        'Código: 3132323',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395294/3132325_1.jpg?v=638987628501670000',
        TRUE
    );
-- Pantalones Niña (2 productos)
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
            WHERE nombre = 'Pantalones Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Pantalón Niña Emily Coco',
        'Código: 3146907',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395313/3146909_1.jpg?v=638987630542970000',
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
            WHERE nombre = 'Pantalones Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Pantalón Niña Dercy Beige Arena',
        'Código: 3131341',
        39.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395317/3131343_1.jpg?v=638987630948670000',
        TRUE
    );
-- Jeans Niña (1 producto)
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
            WHERE nombre = 'Jeans Niña'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Jean Niña Ivy Medium Wash',
        'Código: 3169920',
        39.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395309/3169922_1.jpg?v=638987630130400000',
        TRUE
    );
-- Ropa Interior Niño (1 producto)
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
            WHERE nombre = 'Ropa Interior Niño'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Infantil'
                )
        ),
        'Bvd Niño Carlos Azul Atlántico',
        'Código: 3136823',
        19.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/395345/3136825_1.jpg?v=638987633859700000',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Infantil';