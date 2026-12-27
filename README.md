# Componente Carta

Componente JavaFX que es una carta de juego, pensado para reutilizarse en cualquier juego de cartas. Muestra un anverso con un texto (por ejemplo `A♠`) o un reverso de color, se selecciona con un clic y se voltea con un doble clic.

## Estados

| Reverso | Anverso | Seleccionada | Desactivada |
|---|---|---|---|
| ![Reverso](capturas/reverso.png) | ![Anverso](capturas/anverso.png) | ![Seleccionada](capturas/seleccionada.png) | ![Desactivada](capturas/desactivada.png) |

## Requisitos

- JDK 25
- JavaFX 25 (`javafx.controls` y `javafx.fxml`)

## Instalación en Gradle

1. Descarga `carta-component-1.0.0.jar` desde la sección **Releases** de este repositorio (versión `v1.0.0`).
2. Crea una carpeta `libs` en la raíz de tu proyecto y copia dentro el `.jar`.
3. Configura tu `build.gradle.kts`. El `.jar` no incluye JavaFX, así que tu proyecto debe declararlo:

```kotlin
plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

repositories {
    mavenCentral()
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
}

javafx {
    version = "25.0.4"
    modules = listOf("javafx.controls", "javafx.fxml")
}

dependencies {
    implementation(files("libs/carta-component-1.0.0.jar"))
}
```

4. Añade en `module-info.java`:

```java
requires es.hsanoli.pr32.carta;
```

## Uso en Scene Builder

## Uso en Scene Builder

1. Abriremos Scene Builder y, en **Library**, haremos clic en el engranaje y en **JAR/FXML Manager**.
2. Pulsaremos **Add Library/FXML from file system** y buscaremos `carta-component-1.0.0.jar`.
3. Dejaremos marcada `Carta` y pulsaremos **Import Component**.
4. En **Custom**, arrastraremos `Carta` al lienzo.
5. En el **Inspector** podremos cambiar sus propiedades, como `Valor` o `Boca Arriba`.

## API

### Constructores

| Constructor | Descripción |
|---|---|
| `Carta()` | Carta con los valores por defecto |
| `Carta(String valor, String color)` | Carta con un texto y un color de texto |

### Propiedades

| Propiedad | Tipo | Valor por defecto | Descripción |
|---|---|---|---|
| `valor` | `String` | `A♠` | Texto del anverso |
| `colorTexto` | `String` | `black` | Color CSS del texto |
| `colorReverso` | `String` | `#1565c0` | Color CSS del reverso |
| `bocaArriba` | `boolean` | `false` | `true` muestra el anverso |
| `seleccionada` | `boolean` | `false` | `true` muestra un borde amarillo |
| `desactivada` | `boolean` | `false` | `true` atenúa la carta e ignora los clics |

Cada propiedad tiene su getter, su setter y su método `*Property()`.

### Eventos

| Evento | Atributo | Se lanza cuando |
|---|---|---|
| `CartaEvent.SELECCIONADA` | `onSeleccionada` | Se hace un clic, tanto al seleccionar como al deseleccionar |
| `CartaEvent.VOLTEADA` | `onVolteada` | Se hace doble clic |

El clic simple se aplica medio segundo después, para distinguirlo del doble clic. `CartaEvent.getCarta()` devuelve la carta que lanzó el evento.

Cambiar una propiedad desde el código no lanza estos eventos.

La carta se puede arrastrar (transfiere su `valor` como texto), pero soltarla sobre otra carta no realiza ninguna acción.

### Ejemplo en Java

```java
import es.hsanoli.pr32.carta.Carta;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Ejemplo extends Application {

    @Override
    public void start(Stage stage) {
        Carta carta = new Carta("K♥", "red");
        carta.setMaxSize(90, 130);
        carta.setOnVolteada(e -> System.out.println("Volteada: " + e.getCarta().getValor()));
        carta.seleccionadaProperty().addListener((o, antes, ahora) ->
                System.out.println("Seleccionada: " + ahora));

        stage.setScene(new Scene(new StackPane(carta), 300, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

### Ejemplo en FXML

`mesa.fxml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import es.hsanoli.pr32.carta.Carta?>
<?import javafx.scene.layout.HBox?>

<HBox xmlns:fx="http://javafx.com/fxml" fx:controller="ejemplo.MesaController" spacing="20">
    <Carta valor="K♥" colorTexto="red" bocaArriba="true" onVolteada="#alVoltear" />
    <Carta colorReverso="#2e7d32" />
</HBox>
```

`MesaController.java`:

```java
package ejemplo;

import es.hsanoli.pr32.carta.CartaEvent;
import javafx.fxml.FXML;

public class MesaController {

    @FXML
    private void alVoltear(CartaEvent e) {
        System.out.println("Volteada: " + e.getCarta().getValor());
    }
}
```

En un proyecto modular, el paquete del controlador debe abrirse a FXML con `opens ejemplo to javafx.fxml;`.

## Contribuir

Estructura principal:

| Archivo | Contenido |
|---|---|
| `src/main/java/es/hsanoli/pr32/carta/Carta.java` | Propiedades, clics, arrastre y estilos |
| `src/main/java/es/hsanoli/pr32/carta/CartaEvent.java` | Eventos propios |
| `src/main/resources/es/hsanoli/pr32/carta/carta.fxml` | Estructura visual |
| `src/test/java/es/hsanoli/pr32/carta/CartaTest.java` | Pruebas con JUnit 5 y TestFX |

- **Nuevos estilos de baraja:** añade una propiedad con su getter, setter y `*Property()`, y aplícala en el método `actualizar()`.
- **Animaciones:** lánzalas con un listener sobre la propiedad que cambia, por ejemplo `bocaArriba`.
- **Nuevos eventos:** declara el tipo en `CartaEvent` y su atributo `onX` en `Carta`.

Antes de proponer un cambio, añade su prueba y ejecuta:

```
./gradlew clean test jar
```

El `.jar` se genera en `build/libs/`.