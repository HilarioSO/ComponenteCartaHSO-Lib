package es.hsanoli.pr32.carta;

import javafx.event.Event;
import javafx.event.EventType;

public class CartaEvent extends Event {

    public static final EventType<CartaEvent> ANY = new EventType<>(Event.ANY, "CARTA");
    public static final EventType<CartaEvent> SELECCIONADA = new EventType<>(ANY, "CARTA_SELECCIONADA");
    public static final EventType<CartaEvent> VOLTEADA = new EventType<>(ANY, "CARTA_VOLTEADA");

    public CartaEvent(Carta carta, EventType<CartaEvent> tipo) {
        super(carta, carta, tipo);
    }

    public Carta getCarta() {
        return (Carta) getTarget();
    }
}