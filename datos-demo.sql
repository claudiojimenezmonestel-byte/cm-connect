-- Datos ficticios para una base de demostración.
-- Abrí o seleccioná la base local que usa la aplicación y ejecutá el script una vez.
-- Hibernate debe haber creado las tablas en el primer arranque.
START TRANSACTION;

INSERT INTO categoria_proyecto (nombre, descripcion, activo)
VALUES ('Diseño estructural', 'Categoría ficticia para recorrer el catálogo.', TRUE);
SET @cm_categoria_demo = LAST_INSERT_ID();

INSERT INTO cliente_aliado (nombre, tipo, descripcion, activo)
VALUES ('Cliente de demostración', 'Cliente', 'Registro ficticio.', TRUE);
SET @cm_cliente_demo = LAST_INSERT_ID();

INSERT INTO planta_ingenieria (nombre, tipo, descripcion, capacidad, activo)
VALUES ('Planta de ejemplo', 'Procesamiento', 'Planta ficticia para la demostración.', 'Escala piloto', TRUE);
SET @cm_planta_demo = LAST_INSERT_ID();

INSERT INTO proyecto (
    nombre, descripcion, ubicacion, año_ejecucion, id_categoria, id_cliente, id_planta, activo
)
VALUES (
    'Diseño de planta piloto', 'Proyecto ficticio de diseño y planificación.', 'Costa Rica', 2026,
    @cm_categoria_demo, @cm_cliente_demo, @cm_planta_demo, TRUE
);

COMMIT;
