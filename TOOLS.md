# Herramientas y librerías

## Diseño y maquetación visual

| Herramienta | Función |
|---|---|
| Gluon Scene Builder | Comprobar que el componente se importa desde el `.jar`, se dibuja y permite editar sus propiedades |
| FXML | Definir la estructura visual de la carta en `carta.fxml` |
| Estilos CSS de JavaFX | Dar color, borde y esquinas redondeadas desde el código con `setStyle` |

## Desarrollo, control de versiones y construcción

| Herramienta | Función |
|---|---|
| IntelliJ IDEA | Entorno de desarrollo |
| OpenJDK 25 | Compilar y ejecutar el proyecto |
| Gradle (Kotlin DSL) | Gestionar dependencias, ejecutar, probar y generar el `.jar` |
| Plugin `org.openjfx.javafxplugin` 0.1.0 | Añadir los módulos de JavaFX al proyecto |
| Git y GitHub | Control de versiones, publicación del código y de la Release |
| Claude (Anthropic) | Asistente de IA usado como apoyo en el código, las pruebas y la documentación |

## Pruebas

| Herramienta | Versión | Función |
|---|---|---|
| JUnit 5 | 5.11.4 | Estructurar las pruebas y comprobar resultados |
| JUnit Platform Launcher | La que resuelve Gradle | Permitir que Gradle lance las pruebas |
| TestFX (`testfx-core`, `testfx-junit5`) | 4.0.18 | Simular clics y dobles clics sobre la interfaz |
| Hamcrest | 3.0 | Dependencia que TestFX necesita para compilar |

## Módulos de JavaFX (25.0.4)

| Módulo | Función |
|---|---|
| `javafx.controls` | Controles como `Label` |
| `javafx.fxml` | Cargar `carta.fxml` |
| `javafx.graphics` | Escena, contenedores, eventos de ratón, arrastre y animaciones |
| `javafx.base` | Propiedades observables y base de los eventos |
