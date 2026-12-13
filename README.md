# Sistema de análisis de calificaciones académicas con arquitectura autoadaptativa Java–Scala

**Estudiante:** Valero Huarsaya Bryan Patrick  
**Sección:** 47260  
**GitHub:** [patrickvalero](https://github.com/patrickvalero)  
**Curso:** Programación Orientada a Objetos

## Descripción

Aplicación de consola para registrar estudiantes y calificaciones, consultar promedios y generar reportes. Incluye una demostración controlada de los tres escenarios con datos sintéticos en memoria. El motor autoadaptativo selecciona una implementación compatible según dos métricas de carga (cantidad de estudiantes y cantidad de calificaciones): Java básico, Java Streams o Scala. Los componentes comparten el contrato genérico Java `Strategy<I,O>` y se cargan mediante Java Reflection.

## Requisitos

- JDK 21.
- Conexión a Internet la primera vez que se ejecute Maven Wrapper (descarga Maven 3.9.9 y dependencias).
- Git.

Scala 3.3.6 y las dependencias se descargan automáticamente mediante Maven.

## Compilar y probar

Windows:

```bat
mvnw.cmd clean verify
```

Linux/macOS:

```bash
chmod +x mvnw
./mvnw clean verify
```

## Ejecutar la aplicación

Windows:

```bat
mvnw.cmd -pl launcher exec:java
```

Linux/macOS:

```bash
./mvnw -pl launcher exec:java
```

La base de datos SQLite se crea automáticamente en `data/academic.db` al iniciar la aplicación.

## Estructura

```text
sistema-academico-adaptativo/
├── plugin-api/       # Contrato Strategy, contexto y resultado genérico
├── domain/           # Estudiante, calificación y reportes
├── adaptive-core/    # Monitor, reglas, selector y Reflection
├── plugins-java/     # Java básico y Java Streams
├── plugins-scala/    # Plugin Scala 3.3.6
├── persistence/      # Repositorio JDBC + SQLite
├── launcher/         # Menú de consola
├── db/schema.sql
├── docs/              # Arquitectura y diagramas
├── Doxyfile
├── pom.xml
├── mvnw / mvnw.cmd
└── README.md
```

## Reglas de selección iniciales

| Escenario | Métricas | Plugin |
|---|---|---|
| Pequeño | Hasta 100 estudiantes y 500 notas | Java básico |
| Mediano | Hasta 1 000 estudiantes y 5 000 notas, fuera del escenario pequeño | Java Streams |
| Grande | Supera al menos uno de los límites medianos | Scala |

Los umbrales sirven para demostrar la adaptación de forma reproducible. No se presupone que un lenguaje sea más rápido que otro: el sistema mide el tiempo real de cada ejecución.

## Evidencias pendientes para la entrega

- Captura del menú principal.
- Capturas de registro y consulta de estudiantes/notas.
- Capturas de la demostración de los tres escenarios del motor adaptativo.
- Salida de `mvnw clean verify`.
- Diagrama UML exportado a imagen.
- Historial real de commits y enlace al video, si corresponde.

## Estado

Versión inicial de trabajo. Antes de entregar, ejecutar pruebas en el equipo de desarrollo, revisar los resultados, completar evidencias y publicar el repositorio en GitHub.
