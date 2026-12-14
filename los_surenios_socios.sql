DROP TABLE socios CASCADE CONSTRAINTS;

CREATE TABLE socios (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rut VARCHAR2(12) NOT NULL UNIQUE,
    nombre VARCHAR2(50) NOT NULL,
    apellido VARCHAR2(50) NOT NULL,
    email VARCHAR2(100) NOT NULL,
    telefono VARCHAR2(15) NOT NULL
);



-- INSERTS Socios:
INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('18.456.789-2', 'Felipe', 'Gonzalez', 'felipe.gonzalez@gmail.com', '+56987654321');

INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('16.234.567-8', 'Camila', 'Rodriguez', 'camila.rodriguez@gmail.com', '+56976543210');

INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('19.876.543-1', 'Sebastian', 'Muñoz', 'sebastian.munoz@gmail.com', '+56965432109');

INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('17.345.678-5', 'Valentina', 'Fernandez', 'valentina.fernandez@gmail.com', '+56954321098');

INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('15.678.901-3', 'Diego', 'Contreras', 'diego.contreras@gmail.com', '+56943210987');

INSERT INTO socios (rut, nombre, apellido, email, telefono)
VALUES ('20.123.456-7', 'Francisca', 'Perez', 'francisca.perez@gmail.com', '+56932109876');

COMMIT;

SELECT *
FROM socios
ORDER BY id ASC;