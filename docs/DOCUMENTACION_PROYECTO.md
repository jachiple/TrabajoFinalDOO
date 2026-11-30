# Documentación continua del proyecto EFT

Este documento reúne la evolución del proyecto para facilitar la entrega, la demostración y la defensa oral. Cada integrante y agente debe actualizarlo después de un cambio importante.

## Estado actual

- Caso asignado: AudioNorte, sistema de gestión para un estudio de producción sonora.
- Variantes asignadas: R1 e I4.
- Aplicación de escritorio prevista con Java 21, JavaFX, Maven y MySQL.
- Arquitectura acordada con MVC, Repository y DAO.
- Repositorio privado configurado para el trabajo de dos integrantes.

## Decisiones técnicas vigentes

| Fecha | Decisión | Motivo | Estado |
| --- | --- | --- | --- |
| 2026-11-25 | Usar Java 21, JavaFX y Maven | Stack definido para el proyecto EFT | Confirmada |
| 2026-11-25 | Usar MySQL mediante JDBC | Cumple la persistencia relacional exigida | Confirmada |
| 2026-11-25 | Aplicar MVC, Repository y DAO | Mantiene separadas la interfaz, el negocio y la persistencia | Confirmada |
| 2026-11-25 | Mantener instrucciones comunes en `AGENTS.md` | Permite que ambos agentes trabajen con las mismas reglas | Implementada |
| 2026-11-25 | Hacer commit y push después de cada cambio de archivos | Mantiene GitHub actualizado para ambos integrantes y agentes | Confirmada |
| 2026-11-28 | Implementar el caso AudioNorte con variantes R1 e I4 | Es la asignación oficial indicada en el documento del caso | Confirmada |
| 2026-11-28 | Modelar `OrdenAudio`, `Grabacion`, `Mezcla`, `Artista` y `Resumible` | Representa la jerarquía, relación e interfaz exigidas | Confirmada |

## Arquitectura

Flujo previsto de comunicación

```text
Vista → Controller → Repository → DAO → ConexionBD → MySQL
```

Responsabilidades previstas

- `model` contendrá clases, herencia, interfaces, validaciones y cálculos.
- `controller` gestionará eventos, formularios, navegación y tablas.
- `repository` expondrá las operaciones del negocio y coordinará el DAO.
- `dao` contendrá SQL parametrizado y conversión entre registros y objetos.
- `conexion` abrirá conexiones JDBC.
- `exception` contendrá excepciones propias de validación y persistencia.

El modelo y las dependencias propuestas están documentados en [el diagrama UML de clases](DIAGRAMA_CLASES.md).

## Modelo de dominio

- `OrdenAudio` es la clase abstracta con código, descripción, sesiones, estado y artista.
- `Grabacion` agrega cantidad de pistas y formato; calcula el valor según tarifa mono o estéreo.
- `Mezcla` agrega género y tipo de entrega; calcula el valor sumando tarifa y recargo.
- `Resumible` define `obtenerResumen()` para ambos subtipos.
- `Artista` se relaciona con cero o muchas órdenes y cada orden pertenece a un artista.
- R1 controla el avance secuencial de estados y bloquea edición y eliminación al finalizar.
- I4 exige mostrar cantidad total de órdenes y suma de valores después de cada operación.

## Funciones implementadas

Aún no hay funciones de la aplicación implementadas. Cuando se agregue una función se registrará aquí con su propósito, clases involucradas, flujo de uso y evidencia de prueba.

## Base de datos

MySQL es la base seleccionada. El MER debe representar `Artista`, `OrdenAudio` y sus subtipos sin perder atributos, con relación 1:N, unicidad de códigos y restricciones coherentes. Quedan pendientes el diseño físico y el script de creación y población.

## Interfaz

La aplicación usará JavaFX, FXML, `TableView`, `ObservableList`, CSS propio y formularios secundarios. Debe buscar por código de orden o nombre de artista, activar campos según el subtipo y mostrar permanentemente la cantidad y el valor total de las órdenes.

## Pruebas y verificaciones

| Fecha | Elemento verificado | Resultado |
| --- | --- | --- |
| 2026-11-25 | Reglas compartidas del repositorio | `AGENTS.md` creado y publicado en `main` |
| 2026-11-25 | Requisitos del documento maestro | Siete páginas revisadas y requisitos incorporados a las reglas compartidas |
| 2026-11-28 | Caso AudioNorte | Seis páginas revisadas; dominio, reglas, requisitos y variantes R1 e I4 identificados |
| 2026-11-28 | Diagrama UML de clases | Jerarquía, interfaz, relación, enumeraciones y capas técnicas documentadas |

## Historial de trabajo

### 2026-11-25 Configuración inicial

- Se conectó el repositorio local con GitHub.
- Se creó `AGENTS.md` con el stack, restricciones, arquitectura, verificación y reglas de colaboración.
- Se publicó el primer commit en la rama `main`.
- Se creó esta documentación continua para registrar la evolución del proyecto.

### 2026-11-25 Publicación continua en GitHub

- Se autorizó de forma permanente crear un commit y hacer `push` después de cada cambio de archivos solicitado y verificado.
- Cada commit debe incluir únicamente los archivos relacionados con la tarea realizada.
- Los cambios de historial, merges y `push --force` siguen requiriendo una solicitud explícita.

### 2026-11-28 Inicio de clases del modelo

- Se incorporó la base Maven/JavaFX del proyecto.
- Se agregaron `Artista`, `OrdenAudio` y `EstadoOrden` dentro de `src/main/java/cl/duoc/audionorte/modelo`.
- `OrdenAudio` ya valida código `AUD-####`, descripción, sesiones, artista y avance secuencial de estados.
- `Artista` ya valida código `ENT-####`, nombre y correo.
- La compilación Maven quedó pendiente por falta de resolución local de dependencias antiguas; se verificará nuevamente al disponer del entorno Maven completo.

### 2026-11-29 Modelo ampliado y Java 21

- Se agregaron `ValidacionException`, `Resumible`, `Grabacion` y `Mezcla`.
- Se actualizaron `Artista` y `OrdenAudio` para usar la excepción de validación y completar las reglas de los subtipos.
- Se configuró el `maven-compiler-plugin` para compilar con Java 21.

### 2026-11-29 Persistencia inicial

- Se agregaron `ConexionMySQL`, `ArtistaDAO`, `OrdenAudioDAO` y `OrdenAudioMySQLDAO`.
- Se incorporaron `PersistenciaException` y la excepción de validación del paquete de persistencia.
- El DAO de órdenes usa `PreparedStatement`, reconstruye `Grabacion` o `Mezcla` y traduce errores SQL a `PersistenciaException`.
- La conexión mantiene las credenciales vacías hasta configurar el entorno de base de datos; no se incorporaron secretos.
- La compilación directa del código Java del dominio y persistencia pasó con `javac --release 21`.

### 2026-11-28 Análisis del caso AudioNorte

- Se reemplazó el estado pendiente por el caso de negocio definitivo AudioNorte.
- Se identificaron las clases `OrdenAudio`, `Grabacion`, `Mezcla` y `Artista`, además de la interfaz `Resumible`.
- Se incorporaron las fórmulas de cálculo, validaciones, relación 1:N y estados de las órdenes.
- Se limitaron las variantes a R1 e I4, tal como indica la asignación.
- Se creó el diagrama UML de clases y se actualizaron las reglas compartidas para los agentes.

### 2026-11-28 Diagrama simplificado del dominio

- Se creó una imagen enfocada en `OrdenAudio`, `Grabacion`, `Mezcla` y `Resumible` para guiar el inicio de la implementación.
- Se conservaron los atributos, métodos de negocio, relaciones de herencia e implementación y fórmulas principales.
- Se omitieron las capas de persistencia y aplicación para facilitar la lectura del modelo central.

## Pendientes

- Definir versión de JavaFX y dependencias Maven.
- Convertir el modelo UML en clases Java y ajustar detalles durante la implementación.
- Crear el MER normalizado y el script SQL para AudioNorte.
- Implementar modelo, persistencia, interfaz y pruebas de aceptación.
- Registrar el usuario del docente como colaborador cuando sea informado.

## Preparación de la defensa

Esta sección se completará con ejemplos reales del proyecto. Ambos integrantes deberán poder explicar

- por qué `OrdenAudio` es abstracta y cómo `Grabacion` y `Mezcla` calculan valores polimórficamente
- cómo `Resumible` define un contrato distinto de las interfaces DAO
- la relación entre `Artista` y sus órdenes y las validaciones de códigos
- cómo R1 controla los estados y cómo I4 calcula los totales
- el flujo entre FXML, Controller, Repository, DAO y MySQL
- el uso de `TableView`, `ObservableList`, JDBC, `PreparedStatement` y `ResultSet`
- el MER, las claves primarias y foráneas y las relaciones
- el CRUD, la búsqueda, las validaciones, los cálculos y la persistencia
- los cambios propios y los cambios realizados por el compañero

## Formato para nuevas entradas

```markdown
### AAAA-MM-DD Título del cambio

- Objetivo
- Cambios realizados
- Funciones o componentes afectados
- Decisiones y motivo
- Verificación realizada y resultado
- Integrante responsable
- Commit relacionado
- Pendientes derivados
```
