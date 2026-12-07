CREATE DATABASE IF NOT EXISTS audionorte CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Define una contraseña local antes de ejecutar este script.
CREATE USER IF NOT EXISTS 'admin_audionorte'@'localhost'
    IDENTIFIED BY 'CAMBIAR_CONTRASENA_LOCAL';

GRANT SELECT, INSERT, UPDATE, DELETE
    ON audionorte.* TO 'admin_audionorte'@'localhost';
