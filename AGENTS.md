# Reglas compartidas para agentes

## Estado y alcance

- El caso asignado es AudioNorte, un sistema de escritorio para gestionar solicitudes de producción sonora de tipo `Grabacion` y `Mezcla`.
- Implementar únicamente las variantes R1 e I4. R2, R3, R4, I1, I2 e I3 son referencias y no deben implementarse.
- No convertir supuestos en requisitos. Pedir confirmación si una decisión no está resuelta por el caso o cambia el diseño evaluado.

## Modelo de dominio AudioNorte

- `OrdenAudio` es abstracta y contiene código, descripción, cantidad de sesiones, estado y referencia obligatoria a `Artista`.
- `Grabacion` agrega pistas entre 1 y 500 y formato `MONO` o `ESTEREO`. Su valor es sesiones × pistas × tarifa, con $50 para mono y $150 para estéreo.
- `Mezcla` agrega género `VOZ` o `INSTRUMENTAL` y entrega `DIGITAL` o `MASTERIZADA`. Su valor es sesiones × (tarifa de género + recargo de entrega): $2.000 o $3.500, más $0 o $500.
- `Grabacion` y `Mezcla` heredan de `OrdenAudio`, redefinen `calcularValor()` e implementan `Resumible.obtenerResumen()`.
- `Artista` usa código `ENT-` seguido de cuatro dígitos, nombre obligatorio y correo válido. Un artista tiene cero o muchas órdenes; cada orden pertenece a un artista.
- El código de orden usa `AUD-` seguido de cuatro dígitos, es único entre subtipos e inmutable después del registro.
- Toda orden inicia en `PENDIENTE`. R1 solo permite `PENDIENTE` → `EN_PROCESO` → `FINALIZADA`; una orden finalizada no se edita ni elimina.
- La cantidad de sesiones debe estar entre 1 y 100. Usar excepciones específicas para validación y persistencia.
- Usar únicamente datos ficticios para artistas, correos y registros de prueba; no incorporar datos personales reales ni servicios externos.
- Mantener actualizado `docs/DIAGRAMA_CLASES.md` si cambia el modelo.

## Stack acordado

- Usar Java 21, Maven con `pom.xml` y JavaFX Maven Plugin.
- Construir una aplicación de escritorio con JavaFX, FXML y CSS propio.
- Usar MySQL mediante JDBC y MySQL Connector/J.
- Aplicar MVC con capas `model`, `controller`, `repository`, `dao`, `conexion` y `exception`.
- No añadir Spring Boot, Hibernate, JPA ni capas adicionales sin autorización explícita.

## Requisitos funcionales y POO

- Registrar órdenes en una vista secundaria, seleccionando un artista existente o registrándolo durante el ingreso.
- Implementar CRUD completo y búsqueda en tiempo real por código de orden o nombre del artista con `TableView` y `ObservableList`.
- Al seleccionar una fila, cargar sus datos en el formulario. Bloquear el código durante la edición y permitir cancelar sin cambios.
- Habilitar únicamente los campos del subtipo seleccionado y no procesar valores de campos deshabilitados.
- Confirmar antes de eliminar e informar cuando no exista una selección.
- I4 muestra permanentemente la cantidad total de órdenes y la suma de sus valores, actualizadas después de cada operación.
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
