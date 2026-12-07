CREATE DATABASE IF NOT EXISTS audionorte CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE audionorte;

DROP TABLE IF EXISTS orden_audio;
DROP TABLE IF EXISTS artista;
DROP TABLE IF EXISTS tipos_orden;


CREATE TABLE tipos_orden (
                             id_tipo INT NOT NULL,
                             descripcion VARCHAR(30) NOT NULL,
                             CONSTRAINT pk_tipos_orden PRIMARY KEY (id_tipo),
                             CONSTRAINT uq_tipos_orden_descripcion UNIQUE (descripcion)
);

CREATE TABLE artista (
                         codigo VARCHAR(20) NOT NULL,
                         nombre VARCHAR(100) NOT NULL,
                         correo VARCHAR(100) NOT NULL,
                         CONSTRAINT pk_artista PRIMARY KEY (codigo),
                         CONSTRAINT uq_artista_correo UNIQUE (correo)
);

-- formato y pistas: solo para Grabación
-- genero y entrega: solo para Mezcla
-- orden audio si o si necesita un artista para poder empezar pq es su fk
CREATE TABLE orden_audio (
                             id INT NOT NULL AUTO_INCREMENT,
                             id_tipo INT NOT NULL,
                             codigo VARCHAR(20) NOT NULL,
                             descripcion VARCHAR(80) NOT NULL,
                             cantidad_sesiones INT NOT NULL,
                             estado_orden VARCHAR(20) NOT NULL,
                             codigo_artista VARCHAR(20) NOT NULL,
                             formato VARCHAR(20) NULL,
                             pistas INT NULL,
                             genero VARCHAR(50) NULL,
                             entrega VARCHAR(50) NULL,
                             CONSTRAINT pk_orden_audio PRIMARY KEY (id),
                             CONSTRAINT uq_orden_audio_codigo UNIQUE (codigo),
                             CONSTRAINT fk_orden_audio_tipo
                                 FOREIGN KEY (id_tipo)
                                     REFERENCES tipos_orden (id_tipo),
                             CONSTRAINT fk_orden_audio_artista
                                 FOREIGN KEY (codigo_artista)
                                     REFERENCES artista (codigo),
                             CONSTRAINT ck_orden_audio_sesiones
                                 CHECK (cantidad_sesiones BETWEEN 1 AND 100),
                             CONSTRAINT ck_orden_audio_pistas
                                 CHECK (pistas BETWEEN 1 AND 500)
);

INSERT INTO tipos_orden (id_tipo, descripcion)
VALUES
    (1, 'Grabacion'),
    (2, 'Mezcla');

-- Datos ficticios para poblar tablas
INSERT INTO artista (codigo, nombre, correo) VALUES
                                                 ('ENT-0001', 'Bad Bunnycito', 'bunny@mail.cl'),
                                                 ('ENT-0002', 'Karol Gata', 'karolg@mail.cl'),
                                                 ('ENT-0003', 'Shakiro', 'shakiro@mail.cl'),
                                                 ('ENT-0004', 'Daft Punky', 'daft@mail.cl');

INSERT INTO orden_audio (
    id_tipo, codigo, descripcion, cantidad_sesiones, estado_orden,
    codigo_artista, formato, pistas, genero, entrega
) VALUES
      (1, 'AUD-0003', 'Grabacion', 2, 'PENDIENTE', 'ENT-0001', 'Mono', 10, NULL, NULL),
      (2, 'AUD-0004', 'Mezcla', 3, 'PENDIENTE', 'ENT-0002', NULL, NULL, 'Instrumental', 'Masterizada'),
      (1, 'AUD-0005', 'Grabacion', 4, 'PENDIENTE', 'ENT-0003', 'Estereo', 16, NULL, NULL),
      (2, 'AUD-0006', 'Mezcla', 1, 'PENDIENTE', 'ENT-0004', NULL, NULL, 'Voz', 'Digital');