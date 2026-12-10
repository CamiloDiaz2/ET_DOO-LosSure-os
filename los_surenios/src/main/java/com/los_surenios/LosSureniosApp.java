package com.los_surenios;

import com.los_surenios.view.JuegoView;

import javafx.application.Application;
import javafx.stage.Stage;

public class LosSureniosApp extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        JuegoView juegoView = new JuegoView();
        stage.setTitle("Los Sureños - Préstamos de juegos");
        stage.setScene(juegoView.crearEscena());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
