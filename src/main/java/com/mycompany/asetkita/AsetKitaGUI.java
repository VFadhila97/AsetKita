package com.mycompany.asetkita;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class AsetKitaGUI extends Application {

    private static final int LEBAR_JENDELA = 750;
    private static final int TINGGI_JENDELA = 620;


    @Override
    public void start(Stage primaryStage) {
        AsetView view = new AsetView();
        new AsetController(view);

        Scene sceneUtama = new Scene(view.getLayoutUtama(), LEBAR_JENDELA, TINGGI_JENDELA);
        primaryStage.setTitle("AsetKita - Manajemen Aset UMKM");
        primaryStage.setScene(sceneUtama);
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}