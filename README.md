PROYECTO AUDIONORTE - APLICACIÓN DE PRODUCCIÓN SONORA
====================================================

Asignatura: DSY1102 Programación Orientada a Objetos
Lenguaje: Java 21
Interfaz: JavaFX y FXML
Persistencia: MySQL mediante JDBC

CONTENIDO
---------
pom.xml                                      Configuración Maven, Java 21 y dependencias.
src/main/java/cl/duoc/audionorte/modelo/    Clases del dominio: Artista, OrdenAudio,
                                             Grabacion, Mezcla y Resumible.
src/main/java/cl/duoc/audionorte/dao/       Interfaces DAO y persistencia MySQL.
src/main/java/cl/duoc/audionorte/repository/ Reglas de aplicación y operaciones CRUD.
src/main/java/cl/duoc/audionorte/controller/ Controladores JavaFX y filas de la tabla.
src/main/resources/vista/                    Vistas FXML de la aplicación.
sql/                                         Scripts de creación de la base de datos.

COMO ABRIR EL PROYECTO EN INTELLIJ IDEA
---------------------------------------
1. Abre la carpeta del proyecto con File > Open.
2. Importa el proyecto como proyecto Maven.
3. Verifica que el JDK del proyecto sea Java 21.
4. Recarga el proyecto Maven para descargar JavaFX y MySQL Connector/J.

CONFIGURACIÓN DE LA BASE DE DATOS
---------------------------------
1. Ejecuta `sql/audionorte.sql` en MySQL.
2. Si necesitas un usuario local, revisa `sql/crear_usuario.sql` y cambia
   `CAMBIAR_CONTRASENA_LOCAL` por una contraseña propia antes de ejecutarlo.
3. Configura las variables de entorno antes de iniciar la aplicación:

   AUDIONORTE_DB_URL=jdbc:mysql://localhost:3306/audionorte
   AUDIONORTE_DB_USER=admin_audionorte
   AUDIONORTE_DB_PASSWORD=tu_contrasena_local

La contraseña no se guarda en el repositorio.

COMO EJECUTAR
-------------
Desde la carpeta del proyecto ejecuta:

    ./mvnw javafx:run

En Windows:

    mvnw.cmd javafx:run

MODELO PRINCIPAL
----------------
OrdenAudio es la clase abstracta con código, descripción, sesiones, estado y artista.
Grabacion y Mezcla heredan de OrdenAudio, calculan su valor e implementan Resumible.
La aplicación permite avanzar los estados PENDIENTE, EN_PROCESO y FINALIZADA.

FUNCIONES DISPONIBLES
---------------------
- Registrar solicitudes de Grabacion o Mezcla.
- Buscar en tiempo real por código o nombre del artista.
- Mostrar las solicitudes en una tabla.
- Editar, eliminar y avanzar el estado de una solicitud.
- Mostrar el total de solicitudes y el valor acumulado.
- Persistir artistas y órdenes en MySQL.

ESTADO DEL PROYECTO
-------------------
La base del modelo, persistencia y vistas JavaFX está implementada. Los controladores
continúan en desarrollo y deben probarse con una base MySQL configurada antes de la entrega.
