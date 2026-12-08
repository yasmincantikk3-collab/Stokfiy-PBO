package com.mycompany.stokfiy;

import com.mycompany.stokfiy.controller.StokfiyController;
import com.mycompany.stokfiy.model.ManajemenStok;
import com.mycompany.stokfiy.view.StokfiyView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Titik masuk utama (Entry Point) aplikasi JavaFX Stokfiy.
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        ManajemenStok model = new ManajemenStok();
        StokfiyView view = new StokfiyView();
        new StokfiyController(model, view);

        Scene scene = new Scene(view.getRoot(), 980, 620);
        primaryStage.setTitle("STOKFIY - Manajemen UMKM");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Meluncurkan aplikasi JavaFX.
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        launch(args);
    }
}