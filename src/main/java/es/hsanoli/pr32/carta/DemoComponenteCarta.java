package es.hsanoli.pr32.carta;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DemoComponenteCarta extends Application {

    @Override
    public void start(Stage stage) {
        Label estado = new Label("Clic: seleccionar. Doble clic: voltear.");
        estado.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        Carta desactivada = new Carta("J♦", "red");
        desactivada.setDesactivada(true);

        HBox mesa = new HBox(20,
                new Carta("A♥", "red"),
                new Carta("K♠", "black"),
                new Carta("Q♣", "black")
                ,desactivada);
        mesa.setAlignment(Pos.CENTER);

        VBox raiz = new VBox(20, estado, mesa);
        raiz.setAlignment(Pos.CENTER);
        raiz.setStyle("-fx-background-color: #1b5e20;");



        raiz.addEventHandler(CartaEvent.SELECCIONADA, e ->
                estado.setText("Seleccionada: " + e.getCarta().getValor()
                        + " (" + e.getCarta().isSeleccionada() + ")"));
        raiz.addEventHandler(CartaEvent.VOLTEADA, e ->
                estado.setText("Volteada: " + e.getCarta().getValor()
                        + " (Boca arriba: " + e.getCarta().isBocaArriba() + ")"));

        stage.setTitle("Demo Componente Carta");
        stage.setScene(new Scene(raiz, 560, 260));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}