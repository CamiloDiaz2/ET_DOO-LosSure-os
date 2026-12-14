DROP TABLE juegos_de_mesa CASCADE CONSTRAINTS;

CREATE TABLE juegos_de_mesa (
    -- JuegoDeMesa
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipo VARCHAR2(20) NOT NULL,
    codigo VARCHAR2(10) NOT NULL UNIQUE,
    nombre VARCHAR2(80) NOT NULL,
    editorial VARCHAR2(50) NOT NULL,
    distribuidora VARCHAR2(50) NOT NULL,
    descripcion VARCHAR2(255) NOT NULL,
    tarifa_diaria NUMBER(5) NOT NULL,
    dias_prestamo NUMBER(2) NOT NULL,

    -- JuegoFamiliar
    cantidad_jugadores NUMBER(2),
    edad_minima_recomendada NUMBER(2),

    -- JuegoEstrategia
    nivel_complejidad NUMBER(2),
    requiere_dados CHAR(1),

    -- JuegoRol
    cantidad_dados NUMBER(2),
    cantidad_personajes NUMBER(1)
);



-- INSERTS Juegos familiares:
INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('FAMILIAR', 'FAM0000001', 'Catan', 'Devir', 'Devir Chile', 'Juego de estrategia familiar donde los jugadores colonizan una isla mediante la recoleccion de recursos.', 3500, 7, 4, 10, NULL, NULL, NULL, NULL);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('FAMILIAR', 'FAM0000002', 'Dixit', 'Libellud', 'Asmodee', 'Juego de creatividad e imaginacion donde los participantes interpretan ilustraciones mediante pistas.', 2500, 5, 6, 8, NULL, NULL, NULL, NULL);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('FAMILIAR', 'FAM0000003', 'Ticket to Ride', 'Days of Wonder', 'Asmodee', 'Juego familiar donde los participantes construyen rutas ferroviarias para conectar distintas ciudades.', 3000, 7, 5, 8, NULL, NULL, NULL, NULL);



-- INSERTS Juegos de estrategia:
INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ESTRATEGIA', 'EST0000001', 'Risk', 'Hasbro', 'Hasbro Gaming', 'Juego de estrategia donde los participantes compiten por conquistar territorios y dominar el mundo.', 4000,10, NULL, NULL, 7, 'S', NULL, NULL);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ESTRATEGIA', 'EST0000002', 'Carcassonne', 'Hans im Gluck', 'Devir', 'Juego de colocacion de losetas donde los jugadores construyen ciudades, caminos y monasterios.', 3000, 7, NULL, NULL, 5, 'N', NULL, NULL);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ESTRATEGIA', 'EST0000003', '7 Wonders', 'Repos Production', 'Asmodee', 'Juego de estrategia y desarrollo de civilizaciones donde los jugadores construyen maravillas y administran recursos.', 4500, 10, NULL, NULL, 8, 'N', NULL, NULL);



-- INSERTS Juegos de rol:
INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ROL', 'ROL0000001', 'Dungeons and Dragons', 'Wizards of the Coast', 'Hasbro', 'Juego de rol de fantasia donde los participantes interpretan personajes y viven aventuras narrativas.', 5000, 15, NULL, NULL, NULL, NULL, 8, 5);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ROL', 'ROL0000002', 'Call of Cthulhu', 'Chaosium', 'Edge Studio', 'Juego de rol de investigacion y terror basado en el universo literario de H. P. Lovecraft.', 4500, 12, NULL, NULL, NULL, NULL, 10, 4);

INSERT INTO juegos_de_mesa (tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifa_diaria, dias_prestamo, cantidad_jugadores, edad_minima_recomendada, nivel_complejidad, requiere_dados, cantidad_dados, cantidad_personajes)
VALUES ('ROL', 'ROL0000003', 'Vampiro La Mascarada', 'White Wolf', 'Renegade Game Studios', 'Juego de rol narrativo donde los jugadores interpretan vampiros que deben sobrevivir en una sociedad secreta.', 4000, 10, NULL, NULL, NULL, NULL, 6, 3);

COMMIT;

SELECT *
FROM juegos_de_mesa
ORDER BY id ASC;