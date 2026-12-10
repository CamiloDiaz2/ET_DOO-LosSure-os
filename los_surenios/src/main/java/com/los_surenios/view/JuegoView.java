package com.los_surenios.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class JuegoView {
    public Scene crearEscena() {
        Label titulo = new Label("Los Sureños - Prestamos de juegos");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        VBox arriba = new VBox(8, titulo);
        arriba.setPadding(new Insets(12));

        BorderPane raiz = new BorderPane();
        raiz.setTop(arriba);
        return new Scene(raiz, 1250, 660);
    }
}
