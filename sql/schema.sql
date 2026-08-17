CREATE TABLE IF NOT EXISTS ciudadano (
    id_ciudadano INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    apellidos TEXT NOT NULL,
    curp TEXT UNIQUE NOT NULL,
    correo TEXT
);

CREATE TABLE IF NOT EXISTS tipo_licencia (
    id_tipo_licencia INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    vigencia_anios INTEGER NOT NULL,
    costo REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS solicitud_tramite (
    id_solicitud INTEGER PRIMARY KEY AUTOINCREMENT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    estado TEXT DEFAULT 'EN_PROCESO',
    id_ciudadano INTEGER NOT NULL,
    id_tipo_licencia INTEGER NOT NULL,
    FOREIGN KEY (id_ciudadano) REFERENCES ciudadano(id_ciudadano),
    FOREIGN KEY (id_tipo_licencia) REFERENCES tipo_licencia(id_tipo_licencia)
);

-- Insertar datos de prueba
INSERT INTO tipo_licencia (nombre, vigencia_anios, costo) VALUES ('Tipo A (Automovilista)', 3, 1040.00);
INSERT INTO ciudadano (nombre, apellidos, curp, correo) VALUES ('Ana', 'López', 'LOPA950101MDFXXX', 'ana@email.com');