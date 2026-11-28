# Diagrama UML de clases de AudioNorte

El diagrama representa el modelo del caso AudioNorte, sus reglas principales y la propuesta de integración con DAO, Repository y controladores JavaFX.

## Modelo principal para comenzar el desarrollo

Esta versión simplificada muestra únicamente la clase padre, las dos clases hijas y la interfaz de negocio. Omite getters, setters, constructores y capas técnicas para destacar los atributos y métodos propios del dominio.

![Modelo principal de clases de AudioNorte](uml/AudioNorte-Dominio.svg)

El atributo `artista` conserva la referencia obligatoria a `Artista`, aunque esa entidad no se dibuja en esta versión reducida.

La imagen también está disponible en [`PNG`](uml/AudioNorte-Dominio.png) y su fuente editable en [`PlantUML`](uml/AudioNorte-Dominio.puml).

## Modelo completo con arquitectura

![Diagrama UML de clases de AudioNorte](uml/AudioNorte.svg)

## Lectura del modelo

- `OrdenAudio` concentra los datos comunes y declara el cálculo polimórfico.
- `Grabacion` y `Mezcla` heredan de `OrdenAudio` e implementan `Resumible`.
- `Artista` mantiene una relación uno a muchos con las órdenes.
- Las enumeraciones limitan estados, formatos, géneros y tipos de entrega a las opciones válidas.
- `AudioNorteRepository` centraliza las operaciones y depende de los contratos DAO.
- Los controladores usan el Repository y no acceden directamente a SQL.
- R1 se refleja en `avanzarEstado()` y en el bloqueo de órdenes finalizadas.
- I4 se refleja en los métodos que obtienen la cantidad y el valor total.

## Reglas reflejadas

- Código de orden con formato `AUD-####`, único e inmutable.
- Código de artista con formato `ENT-####`, nombre obligatorio y correo válido.
- Sesiones entre 1 y 100.
- Grabación con 1 a 500 pistas y formato mono o estéreo.
- Mezcla con género voz o instrumental y entrega digital o masterizada.
- Persistencia mediante SQL parametrizado y mapeo al subtipo correcto.

El archivo fuente editable del modelo completo está en [`uml/AudioNorte.puml`](uml/AudioNorte.puml).
