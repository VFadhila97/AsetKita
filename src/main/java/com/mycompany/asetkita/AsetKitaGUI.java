package com.mycompany.asetkita;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Kelas utama JavaFX yang merakit View dan Controller ke dalam jendela aplikasi
public class AsetKitaGUI extends Application {

    private static final int LEBAR_JENDELA = 820;
    private static final int TINGGI_JENDELA = 640;

    // Menginisialisasi objek AsetView, AsetController, dan menampilkan Stage
    @Override
    public void start(Stage primaryStage) {
        AsetView view = new AsetView();
        new AsetController(view);

        Scene sceneUtama = new Scene(view.getLayoutUtama(), LEBAR_JENDELA, TINGGI_JENDELA);
        primaryStage.setTitle("AsetKita - Manajemen Aset UMKM");
        primaryStage.setScene(sceneUtama);
        primaryStage.show();
    }

    // Titik masuk eksekusi JavaFX
    public static void main(String[] args) {
        launch(args);
    }
}