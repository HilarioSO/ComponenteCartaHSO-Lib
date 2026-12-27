package es.hsanoli.pr32.carta;

import javafx.animation.PauseTransition;
import javafx.beans.property.*;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.input.*;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.io.IOException;

public class Carta extends StackPane {

    @FXML private Label lblValorCarta;
    @FXML private StackPane panelReverso;

    private final StringProperty valor = new SimpleStringProperty(this, "valor", "A♠");
    private final StringProperty colorTexto = new SimpleStringProperty(this, "colorTexto", "black");
    private final StringProperty colorReverso = new SimpleStringProperty(this, "colorReverso", "#1565c0");
    private final BooleanProperty bocaArriba = new SimpleBooleanProperty(this, "bocaArriba", false);
    private final BooleanProperty seleccionada = new SimpleBooleanProperty(this, "seleccionada", false);
    private final BooleanProperty desactivada = new SimpleBooleanProperty(this, "desactivada", false);

    private final ObjectProperty<EventHandler<CartaEvent>> onSeleccionada =
            new SimpleObjectProperty<>(this, "onSeleccionada") {
                @Override
                protected void invalidated() {
                    setEventHandler(CartaEvent.SELECCIONADA, get());
                }
            };

    private final ObjectProperty<EventHandler<CartaEvent>> onVolteada =
            new SimpleObjectProperty<>(this, "onVolteada") {
                @Override
                protected void invalidated() {
                    setEventHandler(CartaEvent.VOLTEADA, get());
                }
            };

    private final PauseTransition esperaClic = new PauseTransition(Duration.millis(500));

    public Carta() {
        cargarVista();

        lblValorCarta.textProperty().bind(valor);
        lblValorCarta.visibleProperty().bind(bocaArriba);
        panelReverso.visibleProperty().bind(bocaArriba.not());

        colorTexto.addListener((o, a, b) -> actualizar());
        colorReverso.addListener((o, a, b) -> actualizar());
        seleccionada.addListener((o, a, b) -> actualizar());
        desactivada.addListener((o, a, b) -> {
            setDisable(b);
            setOpacity(b ? 0.5 : 1);
        });

        configurarClics();
        configurarArrastre();
        actualizar();
    }

    public Carta(String valor, String color) {
        this();
        setValor(valor);
        setColorTexto(color);
    }

    private void cargarVista() {
        FXMLLoader loader = new FXMLLoader(Carta.class.getResource("carta.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        loader.setClassLoader(Carta.class.getClassLoader());
        try {
            loader.load();
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo cargar carta.fxml", e);
        }
    }

    private void configurarClics() {
        esperaClic.setOnFinished(e -> {
            if (isDesactivada()) return;
            setSeleccionada(!isSeleccionada());
            fireEvent(new CartaEvent(this, CartaEvent.SELECCIONADA));
        });

        addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            if (e.getButton() != MouseButton.PRIMARY || isDesactivada()) return;
            if (e.getClickCount() == 1) {
                esperaClic.playFromStart();
            } else if (e.getClickCount() == 2) {
                esperaClic.stop();
                setBocaArriba(!isBocaArriba());
                fireEvent(new CartaEvent(this, CartaEvent.VOLTEADA));
            }
        });
    }

    private void configurarArrastre() {
        setOnDragDetected(e -> {
            if (!isDesactivada()) {
                Dragboard db = startDragAndDrop(TransferMode.MOVE);
                ClipboardContent contenido = new ClipboardContent();
                contenido.putString(getValor());
                db.setContent(contenido);
            }
            e.consume();
        });
        setOnDragOver(e -> {
            if (e.getGestureSource() != this) e.acceptTransferModes(TransferMode.MOVE);
            e.consume();
        });
        setOnDragDropped(e -> {
            e.setDropCompleted(true);
            e.consume();
        });
    }

    private void actualizar() {
        lblValorCarta.setStyle("-fx-text-fill: " + getColorTexto() + ";");
        panelReverso.setStyle("-fx-background-color: " + getColorReverso() + "; -fx-background-radius: 6;");
        setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-border-radius: 8;"
                + " -fx-border-color: " + (isSeleccionada() ? "#ffeb3b" : "black") + ";"
                + " -fx-border-width: " + (isSeleccionada() ? "3" : "1") + ";");
    }

    public String getValor() { return valor.get(); }
    public void setValor(String v) { valor.set(v); }
    public StringProperty valorProperty() { return valor; }

    public String getColorTexto() { return colorTexto.get(); }
    public void setColorTexto(String c) { colorTexto.set(c); }
    public StringProperty colorTextoProperty() { return colorTexto; }

    public String getColorReverso() { return colorReverso.get(); }
    public void setColorReverso(String c) { colorReverso.set(c); }
    public StringProperty colorReversoProperty() { return colorReverso; }

    public boolean isBocaArriba() { return bocaArriba.get(); }
    public void setBocaArriba(boolean b) { bocaArriba.set(b); }
    public BooleanProperty bocaArribaProperty() { return bocaArriba; }

    public boolean isSeleccionada() { return seleccionada.get(); }
    public void setSeleccionada(boolean s) { seleccionada.set(s); }
    public BooleanProperty seleccionadaProperty() { return seleccionada; }

    public boolean isDesactivada() { return desactivada.get(); }
    public void setDesactivada(boolean d) { desactivada.set(d); }
    public BooleanProperty desactivadaProperty() { return desactivada; }

    public EventHandler<CartaEvent> getOnSeleccionada() { return onSeleccionada.get(); }
    public void setOnSeleccionada(EventHandler<CartaEvent> h) { onSeleccionada.set(h); }
    public ObjectProperty<EventHandler<CartaEvent>> onSeleccionadaProperty() { return onSeleccionada; }

    public EventHandler<CartaEvent> getOnVolteada() { return onVolteada.get(); }
    public void setOnVolteada(EventHandler<CartaEvent> h) { onVolteada.set(h); }
    public ObjectProperty<EventHandler<CartaEvent>> onVolteadaProperty() { return onVolteada; }
}