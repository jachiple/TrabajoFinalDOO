# Documentación continua del proyecto EFT

Este documento reúne la evolución del proyecto para facilitar la entrega, la demostración y la defensa oral. Cada integrante y agente debe actualizarlo después de un cambio importante.

## Estado actual

- Caso de negocio pendiente de asignación por el docente.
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

La estructura definitiva se completará cuando el docente entregue el caso de negocio.

## Funciones implementadas

Aún no hay funciones de la aplicación implementadas. Cuando se agregue una función se registrará aquí con su propósito, clases involucradas, flujo de uso y evidencia de prueba.

## Base de datos

MySQL es la base seleccionada. Quedan pendientes el MER, las tablas, relaciones, restricciones y el script de creación y población hasta conocer el dominio.

## Interfaz

La aplicación usará JavaFX, FXML, `TableView`, `ObservableList`, búsqueda mientras se escribe, navegación, validaciones y CSS propio. Las pantallas y campos definitivos dependen del caso asignado.

## Pruebas y verificaciones

| Fecha | Elemento verificado | Resultado |
| --- | --- | --- |
| 2026-11-25 | Reglas compartidas del repositorio | `AGENTS.md` creado y publicado en `main` |
| 2026-11-25 | Requisitos del documento maestro | Siete páginas revisadas y requisitos incorporados a las reglas compartidas |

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

## Pendientes

- Incorporar el caso de negocio y la variante asignada por el docente.
- Definir nombre del sistema, entidades, atributos y reglas de negocio.
- Definir versión de JavaFX y dependencias Maven.
- Crear el MER y el script SQL.
- Implementar modelo, persistencia, interfaz y pruebas de aceptación.
- Registrar el usuario del docente como colaborador cuando sea informado.

## Preparación de la defensa

Esta sección se completará con ejemplos reales del proyecto. Ambos integrantes deberán poder explicar

- la clase abstracta, las clases derivadas, las interfaces y el polimorfismo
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
