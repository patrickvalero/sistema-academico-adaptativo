# Arquitectura del sistema

La solución se organiza en módulos Maven con responsabilidades separadas. `plugin-api` define el contrato Java común; `domain` contiene las entidades académicas; `adaptive-core` mide la carga, aplica reglas y carga plugins mediante Reflection; `plugins-java` aporta dos estrategias Java; `plugins-scala` aporta una estrategia Scala; `persistence` implementa almacenamiento SQLite mediante JDBC; y `launcher` contiene la consola.

## Flujo de ejecución

1. La consola recupera estudiantes y notas desde SQLite.
2. `GradeBookSnapshot` representa una fotografía de los datos a procesar.
3. `AdaptiveProcessor` calcula dos métricas: cantidad de estudiantes y cantidad de calificaciones.
4. `AdaptiveSelector` aplica las reglas y selecciona el identificador del plugin.
5. `ReflectionPluginLoader` descubre la clase, valida que implemente `Strategy` y la instancia.
6. El componente ejecuta el análisis y devuelve un `AnalysisReport`.
7. El sistema muestra el resultado y guarda el historial en SQLite.

## Reglas iniciales

- Regla 1: hasta 100 estudiantes y 500 notas: `java-basic`.
- Regla 2: hasta 1 000 estudiantes y 5 000 notas, cuando no se cumple la primera regla: `java-streams`.
- Caso restante: `scala-functional`.

Los umbrales son parámetros de demostración para producir tres escenarios reproducibles; no constituyen una afirmación de que Scala sea necesariamente más rápido. El tiempo real se mide y registra para comparar ejecuciones.
