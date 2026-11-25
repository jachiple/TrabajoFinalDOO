# Reglas compartidas para agentes

## Estado y alcance

- El caso de negocio aún no está asignado. No inventar nombres, entidades, atributos, reglas, esquema SQL ni vistas definitivas.
- No convertir supuestos en requisitos. Pedir confirmación si una decisión cambia el diseño o la evaluación.
- Adaptar ejemplos como `Curso` al dominio real; nunca tratarlos como nombres exigidos.

## Stack acordado

- Usar Java 21, Maven con `pom.xml` y JavaFX Maven Plugin.
- Construir una aplicación de escritorio con JavaFX, FXML y CSS propio.
- Usar MySQL mediante JDBC y MySQL Connector/J.
- Aplicar MVC con capas `model`, `controller`, `repository`, `dao`, `conexion` y `exception`.
- No añadir Spring Boot, Hibernate, JPA ni capas adicionales sin autorización explícita.

## Requisitos funcionales y POO

- Incluir clase abstracta y clases derivadas, herencia, interfaz, polimorfismo, excepciones específicas y cálculos o reglas de negocio.
- Implementar CRUD completo, búsqueda mientras se escribe, navegación, validaciones comprensibles, `TableView` y `ObservableList`.
- Al seleccionar una fila, cargar sus datos en el formulario; tras cada operación, sincronizar tabla y lista observable.
- Persistir los registros en la base relacional. No usar TXT, JSON ni memoria como persistencia definitiva.

## Límites de arquitectura y datos

- Mantener el flujo Vista → Controller → Repository → DAO → ConexionBD → MySQL.
- El Controller no ejecuta SQL; el DAO no manipula controles JavaFX; las reglas de negocio no se duplican entre capas.
- Usar SQL parametrizado con `PreparedStatement`, cerrar recursos y traducir errores de persistencia a excepciones propias.
- Entregar un MER normalizado y un script SQL que cree y pueble la base; los datos deben sobrevivir al reinicio.

## Verificación mínima

- Comprobar crear/listar, actualizar/eliminar, entradas inválidas, reglas por clase hija, búsqueda, navegación y persistencia tras reiniciar.
- Verificar que el proyecto arranca con Java 21 y Maven antes de declarar una tarea terminada.

## Documentación continua

- Después de cada cambio importante, actualizar `docs/DOCUMENTACION_PROYECTO.md` con la fecha, objetivo, cambios, decisiones, archivos afectados y verificación realizada.
- Mantener al día las secciones de arquitectura, funciones, base de datos, interfaz, pruebas, pendientes y preparación de la defensa.
- Registrar únicamente hechos comprobados. No incluir secretos ni atribuir trabajo a una persona distinta de quien lo realizó.

## Git y colaboración

- Antes de editar, revisar `git status` y conservar cambios ajenos; hacer cambios pequeños y relacionados con una sola tarea.
- Mantener aportes reales, frecuentes y verificables de ambos integrantes desde sus propias cuentas.
- No fabricar autoría, reescribir el historial ni concentrar todo el trabajo en una sola cuenta.
- No subir contraseñas, tokens ni credenciales.
- Después de cada cambio de archivos solicitado y verificado, crear un commit con los archivos de esa tarea y hacer `push` a la rama actual. Esta regla constituye autorización permanente para esos `push`.
- Si el `push` falla, conservar el commit local, investigar la causa y comunicar el estado.
- No hacer merge, amend, rebase, `push --force` ni reescribir historial sin solicitud explícita.
- La entrega requiere el historial `.git`, código, `pom.xml`, FXML/CSS, SQL, MER y URL del repositorio privado con el docente invitado.
