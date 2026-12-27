package es.hsanoli.pr32.carta;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ApplicationExtension.class)
class CartaTest {

    private static final int ESPERA_MS = 700;

    private Carta carta;

    @Start
    void start(Stage stage) {
        carta = new Carta();
        carta.setMaxSize(90, 130);
        carta.setPrefSize(90, 130);
        stage.setScene(new Scene(new StackPane(carta), 300, 300));
        stage.show();
        stage.toFront();
    }

    @Test
    void estadoInicial() {
        assertEquals("A♠", carta.getValor());
        assertEquals("black", carta.getColorTexto());
        assertEquals("#1565c0", carta.getColorReverso());
        assertFalse(carta.isBocaArriba());
        assertFalse(carta.isSeleccionada());
        assertFalse(carta.isDesactivada());
        assertFalse(carta.isDisabled());
    }

    @Test
    void settersYPropertiesEstanSincronizados(FxRobot robot) {
        AtomicInteger cambios = new AtomicInteger();
        carta.valorProperty().addListener((o, antes, ahora) -> cambios.incrementAndGet());

        robot.interact(() -> {
            carta.setValor("K♥");
            carta.colorTextoProperty().set("red");
            carta.colorReversoProperty().set("green");
            carta.setBocaArriba(true);
            carta.seleccionadaProperty().set(true);
            carta.setDesactivada(true);
        });

        assertEquals("K♥", carta.valorProperty().get());
        assertEquals(1, cambios.get());
        assertEquals("red", carta.getColorTexto());
        assertEquals("green", carta.getColorReverso());
        assertTrue(carta.bocaArribaProperty().get());
        assertTrue(carta.isSeleccionada());
        assertTrue(carta.desactivadaProperty().get());
        assertTrue(carta.isDisabled());
        assertEquals(0.5, carta.getOpacity());
    }

    @Test
    void clicSeleccionaYLanzaEvento(FxRobot robot) {
        AtomicInteger eventos = new AtomicInteger();
        carta.setOnSeleccionada(e -> eventos.incrementAndGet());

        robot.clickOn(carta);
        robot.sleep(ESPERA_MS);

        assertTrue(carta.isSeleccionada());
        assertFalse(carta.isBocaArriba());
        assertEquals(1, eventos.get());
        assertTrue(carta.getStyle().contains("#ffeb3b"));
    }

    @Test
    void dobleClicVolteaSinSeleccionar(FxRobot robot) {
        AtomicInteger volteos = new AtomicInteger();
        AtomicInteger selecciones = new AtomicInteger();
        carta.setOnVolteada(e -> volteos.incrementAndGet());
        carta.setOnSeleccionada(e -> selecciones.incrementAndGet());

        robot.doubleClickOn(carta);
        robot.sleep(ESPERA_MS);

        assertTrue(carta.isBocaArriba());
        assertFalse(carta.isSeleccionada());
        assertEquals(1, volteos.get());
        assertEquals(0, selecciones.get());
        assertTrue(carta.lookup("#lblValorCarta").isVisible());
        assertFalse(carta.lookup("#panelReverso").isVisible());
    }

    @Test
    void desactivadaIgnoraLosClics(FxRobot robot) {
        AtomicInteger eventos = new AtomicInteger();
        carta.addEventHandler(CartaEvent.ANY, e -> eventos.incrementAndGet());
        robot.interact(() -> carta.setDesactivada(true));

        robot.clickOn(carta);
        robot.sleep(ESPERA_MS);
        robot.doubleClickOn(carta);
        robot.sleep(ESPERA_MS);

        assertFalse(carta.isSeleccionada());
        assertFalse(carta.isBocaArriba());
        assertEquals(0, eventos.get());
    }
}
