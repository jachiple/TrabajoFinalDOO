PROYECTO AUDIONORTE - APLICACIÓN DE PRODUCCIÓN SONORA
====================================================

Asignatura: DSY1102 Programación Orientada a Objetos
Lenguaje: Java 21
Interfaz: JavaFX y FXML
Persistencia: MySQL mediante JDBC

DESCRIPCIÓN
-----------
AudioNorte es una aplicación de escritorio para registrar y administrar solicitudes
de producción sonora. El sistema trabaja con dos tipos de solicitud: Grabacion y
Mezcla. Cada solicitud pertenece a un Artista y mantiene un estado que avanza desde
PENDIENTE hasta EN_PROCESO y FINALIZADA.

CONTENIDO DEL PROYECTO
----------------------
pom.xml                                      Configuración Maven, Java 21, JavaFX y MySQL.
src/main/java/cl/duoc/audionorte/Main.java  Punto de entrada de la aplicación JavaFX.
src/main/java/.../modelo/                   Clases del dominio y reglas de negocio.
src/main/java/.../dao/                      Interfaces DAO e implementación MySQL.
src/main/java/.../repository/               Operaciones de aplicación y coordinación de DAO.
src/main/java/.../controller/               Controladores JavaFX y filas de la tabla.
src/main/resources/vista/                   Vistas FXML de la aplicación.
sql/                                         Scripts de creación de la base de datos.

REQUISITOS
----------
- JDK 21.
- Maven mediante el Maven Wrapper incluido.
- MySQL Server en ejecución.
- IntelliJ IDEA u otro IDE compatible con Maven y JavaFX.

COMO ABRIR EL PROYECTO EN INTELLIJ IDEA
---------------------------------------
1. Abre la carpeta raíz con File > Open.
2. Selecciona la opción de importar como proyecto Maven.
3. Configura el JDK del proyecto en Java 21.
4. Recarga Maven para resolver JavaFX y MySQL Connector/J.

CONFIGURACIÓN DE LA BASE DE DATOS
---------------------------------
1. Inicia el servidor MySQL.
2. Ejecuta `sql/audionorte.sql` para crear la base y sus tablas.
3. Ejecuta `sql/crear_usuario.sql` si necesitas crear el usuario local.
4. Si cambias la contraseña del usuario, actualiza la constante `CLAVE` en
   `src/main/java/cl/duoc/audionorte/database/ConexionMySQL.java`.

La configuración de desarrollo usa estos datos ficticios:

    URL: jdbc:mysql://localhost:3306/audionorte
    Usuario: admin_audionorte
    Clave: audioNorte2026

No uses estos valores en un entorno real.

COMO EJECUTAR
-------------
Desde la carpeta raíz del proyecto:

    ./mvnw javafx:run

En Windows:

    mvnw.cmd javafx:run

También puedes ejecutar la clase `cl.duoc.audionorte.Main` desde IntelliJ IDEA.

MODELO PRINCIPAL
----------------
OrdenAudio es la clase abstracta con código, descripción, cantidad de sesiones,
estado y artista.

Grabacion hereda de OrdenAudio y utiliza pistas y formato MONO o ESTEREO. Su valor
se calcula como sesiones por pistas por tarifa.

Mezcla hereda de OrdenAudio y utiliza género VOZ o INSTRUMENTAL y entrega DIGITAL
o MASTERIZADA. Su valor considera la tarifa del género y el recargo de entrega.

Artista identifica a la persona o entidad relacionada con código ENT-####, nombre
y correo. Resumible define el método obtenerResumen().

FUNCIONES IMPLEMENTADAS
-----------------------
- Registrar solicitudes de Grabacion o Mezcla.
- Seleccionar un artista existente o registrar uno nuevo.
- Buscar en tiempo real por código o nombre del artista.
- Mostrar solicitudes en una tabla JavaFX.
- Editar una solicitud seleccionada con el código bloqueado.
- Eliminar solicitudes no finalizadas.
- Avanzar los estados de forma secuencial.
- Mostrar cantidad total y valor acumulado de solicitudes.
- Persistir artistas y órdenes mediante DAO y MySQL.

REGLAS PRINCIPALES
------------------
- Código de solicitud: `AUD-####`, único e inmutable.
- Código de artista: `ENT-####`.
- Sesiones: entre 1 y 100.
- Pistas de Grabacion: entre 1 y 500.
- Una solicitud finalizada no debe editarse ni eliminarse.
- Los datos de prueba deben ser ficticios.

ESTRUCTURA DE PERSISTENCIA
--------------------------
La aplicación separa responsabilidades mediante el flujo:

    Vista JavaFX -> Controller -> Repository -> DAO -> ConexionMySQL -> MySQL

Las interfaces `ArtistaDAO` y `OrdenAudioDAO` definen las operaciones de acceso
a datos. `ArtistaMySQLDAO` y `OrdenAudioMySQLDAO` implementan esas operaciones con
JDBC y `PreparedStatement`.

ESTADO DEL PROYECTO
-------------------
El modelo, la persistencia inicial, las vistas principales, los controladores y
los scripts SQL están incorporados. Antes de la entrega se deben probar todas las
operaciones con MySQL activo y revisar los casos de edición, eliminación, búsqueda
y avance de estado.
