module es.hsanoli.pr32.carta {
    requires transitive javafx.controls;
    requires javafx.fxml;

    opens es.hsanoli.pr32.carta to javafx.fxml;
    exports es.hsanoli.pr32.carta;
}