-- ==============================
-- SCRIPT POSTGRESQL: PRODUCTOS HOMBRE
-- Relacionado con tablas: categoria, subcategoria, productos
-- ==============================
-- PASO 1: Insertar Categoría "Hombre"
INSERT INTO categoria (nombre, descripcion, activo)
VALUES (
        'Hombre',
        'Colección completa para hombre - Ropa casual y formal',
        TRUE
    );
-- PASO 2: Insertar Subcategorías para "Hombre"
INSERT INTO subcategoria (id_categoria, nombre, descripcion, activo)
VALUES (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Hombre'
        ),
        'Polos Cuello Camisa',
        'Polos con cuello tipo camisa para hombre',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Hombre'
        ),
        'Camisas',
        'Camisas casuales y formales para hombre',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Hombre'
        ),
        'Polos',
        'Polos casuales para hombre',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Hombre'
        ),
        'Bermudas',
        'Bermudas y shorts para hombre',
        TRUE
    ),
    (
        (
            SELECT id_categoria
            FROM categoria
            WHERE nombre = 'Hombre'
        ),
        'Blazers',
        'Blazers y sacos para hombre',
        TRUE
    );
-- PASO 3: Insertar Productos
-- Polos Cuello Camisa (2 productos)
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
            WHERE nombre = 'Polos Cuello Camisa'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Polo Cuello Camisa Hombre Muriel Rojo Fuerte',
        'Código: 3140070',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396732/3140071_1.jpg?v=638993787754600000',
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
            WHERE nombre = 'Polos Cuello Camisa'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Polo Cuello Camisa Hombre Giorgio Azul Pacífico',
        'Código: 3147604',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396744/3147605_1.jpg?v=638993789041600000',
        TRUE
    );
-- Camisas (5 productos)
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
            WHERE nombre = 'Camisas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Camisa Hombre Dilan Blanco Optico',
        'Código: 3138345',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396704/3138346_1.jpg?v=638993784634100000',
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
            WHERE nombre = 'Camisas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Camisa Hombre Eider Amarillo Pastel',
        'Código: 3138179',
        39.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396716/3138180_1.jpg?v=638993785927970000',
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
            WHERE nombre = 'Camisas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Camisa Hombre Robert Blanco Optico',
        'Código: 3138238',
        44.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396712/3138239_1.jpg?v=638993785521700000',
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
            WHERE nombre = 'Camisas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Camisa Hombre Bobby Blanco Optico',
        'Código: 3145535',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394765/3145536_1.jpg?v=638987566136930000',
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
            WHERE nombre = 'Camisas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Camisa Hombre Bobby Celeste Dusk',
        'Código: 3145527',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394761/3145529_1.jpg?v=638987565709400000',
        TRUE
    );
-- Polos (3 productos)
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
                    WHERE nombre = 'Hombre'
                )
        ),
        'Polo Hombre Ron Amarillo Pastel',
        'Código: 3164988',
        29.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396676/3164987_1.jpg?v=638993781530630000',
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
            WHERE nombre = 'Polos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Polo Hombre Henry Blanco Optico',
        'Código: 3145692',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394748/3145694_1.jpg?v=638987564340200000',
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
            WHERE nombre = 'Polos'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Polo Hombre Jair Azul Pageant',
        'Código: 3157148',
        34.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394740/3157150_1.jpg?v=638987563275300000',
        TRUE
    );
-- Bermudas (3 productos)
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
            WHERE nombre = 'Bermudas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Bermuda Hombre Yann Coco',
        'Código: 3156611',
        49.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394724/3156611_1.jpg?v=638987561417800000',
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
            WHERE nombre = 'Bermudas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Bermuda Hombre Marvin Beige Oscuro',
        'Código: 3145615',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394728-500-auto?v=638987561854130000&width=500&height=auto&aspect=true',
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
            WHERE nombre = 'Bermudas'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Bermuda Hombre Lionel Light Wash',
        'Código: 3145993',
        64.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/394736/3145994_1.jpg?v=638987562760200000',
        TRUE
    );
-- Blazers (1 producto)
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
            WHERE nombre = 'Blazers'
                AND id_categoria = (
                    SELECT id_categoria
                    FROM categoria
                    WHERE nombre = 'Hombre'
                )
        ),
        'Blazer Hombre Adam Beige Arena',
        'Código: 3134477',
        139.95,
        50,
        'https://topitop.vtexassets.com/arquivos/ids/396724/3134477_1.jpg?v=638993786874270000',
        TRUE
    );
-- ==============================
-- VERIFICACIÓN (Opcional - ejecutar después de los inserts)
-- ==============================
-- SELECT c.nombre AS categoria, s.nombre AS subcategoria, p.nombre AS producto, p.precio, p.imagen_url
-- FROM productos p
-- JOIN subcategoria s ON p.id_subcategoria = s.id_subcategoria
-- JOIN categoria c ON s.id_categoria = c.id_categoria
-- WHERE c.nombre = 'Hombre';