# Sistema de Análisis de Calificaciones Académicas con Arquitectura Autoadaptativa Java–Scala

**Curso:** Programación Orientada a Objetos  
**Estudiante:** Valero Huarsaya Bryan Patrick  
**Sección:** 47260  
**GitHub:** [patrickvalero](https://github.com/patrickvalero)  
**Repositorio:** [sistema-academico-adaptativo](https://github.com/patrickvalero/sistema-academico-adaptativo)  
**Modalidad:** Desarrollo individual (100% de participación).

---

## 1. Descripción del proyecto

El Sistema de Análisis de Calificaciones Académicas es una aplicación de consola desarrollada con Java 21 y Scala 3.3.6, orientada a la gestión de estudiantes y sus calificaciones.

El sistema permite registrar estudiantes, administrar sus notas, calcular promedios, consultar resultados y visualizar información académica.

Su característica principal es la incorporación de una **arquitectura autoadaptativa**, que selecciona automáticamente diferentes implementaciones de procesamiento según el volumen de información que debe analizarse.

Para ello, integra dos implementaciones desarrolladas en Java y una tercera desarrollada en Scala, utilizando un contrato genérico común y mecanismos de carga dinámica mediante Java Reflection.

## 2. Objetivos

- Desarrollar una aplicación que aplique los principios de la programación orientada a objetos.
- Implementar una arquitectura modular con bajo acoplamiento.
- Integrar componentes desarrollados en Java y Scala dentro de una misma JVM.
- Implementar un mecanismo de selección automática de estrategias de procesamiento.
- Gestionar información académica mediante persistencia con SQLite y JDBC.
- Aplicar validaciones, manejo de excepciones y pruebas unitarias.

## 3. Funcionalidades implementadas

La aplicación incorpora las siguientes funcionalidades:

- Registro y consulta de estudiantes.
- Administración de calificaciones por curso.
- Cálculo automático de promedios.
- Identificación del estado académico.
- Generación de reportes estadísticos.
- Validación de datos y prevención de registros duplicados.
- Persistencia de información mediante SQLite.
- Registro del historial de procesamiento.
- Ejecución del motor autoadaptativo.
- Demostración de tres escenarios con datos sintéticos.

## 4. Arquitectura y tecnologías

El proyecto utiliza una arquitectura modular organizada en siete módulos Maven:

| Módulo | Responsabilidad |
|---|---|
| `plugin-api` | Define el contrato genérico Strategy, el contexto y los resultados. |
| `domain` | Contiene las entidades académicas y modelos de dominio. |
| `adaptive-core` | Implementa el monitor, las reglas de adaptación, el selector y Reflection. |
| `plugins-java` | Contiene los procesadores Java básico y Java Streams. |
| `plugins-scala` | Implementa el procesador funcional desarrollado en Scala. |
| `persistence` | Gestiona la persistencia mediante JDBC y SQLite. |
| `launcher` | Contiene el punto de entrada y los menús de consola. |

### Tecnologías utilizadas

- Java 21 LTS.
- Scala 3.3.6.
- Apache Maven 3.9.9.
- SQLite.
- JDBC.
- JUnit 5.
- Git y GitHub.

### Principios y técnicas de programación

La solución aplica interfaces, encapsulamiento, abstracción, herencia y polimorfismo. También utiliza clases genéricas, colecciones, expresiones lambda, Stream API y Java Reflection para facilitar la extensibilidad y el intercambio dinámico de componentes.

## 5. Funcionamiento del motor autoadaptativo

El motor analiza dos métricas de carga:

- Cantidad de estudiantes.
- Cantidad de calificaciones.

A partir de estas métricas, aplica reglas de selección para determinar qué implementación utilizar.

| Escenario | Condición | Implementación |
|---|---|---|
| Pequeño | Hasta 100 estudiantes y 500 calificaciones. | Java básico |
| Mediano | Hasta 1 000 estudiantes y 5 000 calificaciones, fuera del escenario pequeño. | Java Streams |
| Grande | Supera al menos uno de los límites del escenario mediano. | Scala funcional |

Las implementaciones comparten el contrato genérico `Strategy<I,O>`, lo que permite intercambiarlas sin modificar el núcleo de la aplicación.

Java Reflection permite descubrir, validar y cargar dinámicamente la implementación seleccionada.

## 6. Resultados de la demostración

Se realizaron pruebas controladas con datos sintéticos generados en memoria para verificar el funcionamiento de los tres escenarios.

| Escenario | Estudiantes | Calificaciones | Procesador | Tiempo |
|---|---:|---:|---|---:|
| Pequeño | 100 | 300 | Java Basic | 1 ms |
| Mediano | 1 000 | 3 000 | Java Streams | 26 ms |
| Grande | 1 500 | 6 000 | Scala Functional | 204 ms |

Los resultados obtenidos fueron promedios de 14.98, 15.00 y 15.00, respectivamente.

Las mediciones corresponden a una ejecución puntual en el equipo de desarrollo y no representan una comparación de rendimiento general entre los lenguajes.

La demostración utiliza datos sintéticos en memoria y no modifica el padrón real de estudiantes.

## 7. Persistencia y validaciones

La aplicación utiliza SQLite y JDBC para almacenar información académica e historial de procesamiento.

Se realizaron pruebas funcionales para comprobar:

- Registro y consulta de estudiantes.
- Registro y cálculo de calificaciones.
- Rechazo de notas superiores a 20.
- Rechazo de calificaciones negativas.
- Validación de códigos de estudiantes inexistentes.
- Prevención de códigos duplicados.
- Consulta del historial de procesamiento.

## 8. Requisitos de instalación

Para ejecutar el proyecto se necesita:

- JDK 21.
- Sistema operativo Windows, Linux o macOS.
- Git (para clonar y gestionar el repositorio).
- Conexión a Internet durante la primera compilación, para descargar Maven y las dependencias.

Scala 3.3.6 y Apache Maven 3.9.9 se gestionan mediante la configuración del proyecto y Maven Wrapper.

## 9. Compilación y ejecución

### Windows

Clonar el repositorio:

```bash
git clone https://github.com/patrickvalero/sistema-academico-adaptativo.git
cd sistema-academico-adaptativo
```

Compilar y verificar los módulos:

```powershell
.\mvnw.cmd clean verify
```

Instalar los módulos en el repositorio local de Maven:

```powershell
.\mvnw.cmd install
```

Ejecutar la aplicación:

```powershell
.\mvnw.cmd -pl launcher exec:java
```

### Linux / macOS

Clonar el repositorio:

```bash
git clone https://github.com/patrickvalero/sistema-academico-adaptativo.git
cd sistema-academico-adaptativo
```

Dar permisos de ejecución al Wrapper:

```bash
chmod +x mvnw
```

Compilar y verificar:

```bash
./mvnw clean verify
```

Instalar los módulos:

```bash
./mvnw install
```

Ejecutar:

```bash
./mvnw -pl launcher exec:java
```

La base de datos SQLite se crea automáticamente en `data/academic.db` al iniciar la aplicación.

## 10. Estructura del proyecto

```text
sistema-academico-adaptativo/
├── plugin-api/
├── domain/
├── adaptive-core/
├── plugins-java/
├── plugins-scala/
├── persistence/
├── launcher/
├── db/
│   └── schema.sql
├── docs/
│   ├── architecture.md
│   └── diagrams/
├── .github/
├── .gitignore
├── .mvn/
├── Doxyfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 11. Estado de verificación

La versión actual del proyecto ha superado la compilación integral mediante Maven, obteniendo el resultado `BUILD SUCCESS`.

También se verificó el funcionamiento del menú interactivo, el registro de estudiantes, el registro de calificaciones, el cálculo de promedios, las validaciones principales y la demostración de los tres escenarios adaptativos.

## 12. Repositorio y autoría

**Autor:** Valero Huarsaya Bryan Patrick.

**Usuario GitHub:** patrickvalero.

**Repositorio oficial:**  
https://github.com/patrickvalero/sistema-academico-adaptativo

El desarrollo se realiza de manera individual. El historial de commits del repositorio permite identificar los cambios y las contribuciones realizadas durante la implementación.

---

**Proyecto académico desarrollado para el curso de Programación Orientada a Objetos.**