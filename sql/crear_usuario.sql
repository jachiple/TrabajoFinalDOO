CREATE DATABASE IF NOT EXISTS audionorte
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'admin_audionorte'@'localhost'
  IDENTIFIED BY 'audioNorte2026';

GRANT SELECT, INSERT, UPDATE, DELETE
      ON audionorte.*
          TO 'admin_audionorte'@'localhost';