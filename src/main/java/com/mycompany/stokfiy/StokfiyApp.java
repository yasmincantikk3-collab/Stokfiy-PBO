

package com.mycompany.stokfiy;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class StokfiyApp extends Application {

    @Override
    public void start(Stage stage) {

        Label logo = new Label("STOKIFY");
        logo.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #173D70;"
        );

        Label subtitle = new Label(
            "Smart Inventory & Sales Management"
        );

        Label judul = new Label("Tambah Produk");
        judul.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;"
        );

        TextField namaProduk = new TextField();
        namaProduk.setPromptText("Masukkan nama produk");

        TextField hargaProduk = new TextField();
        hargaProduk.setPromptText("Masukkan harga produk");

        TextField stokProduk = new TextField();
        stokProduk.setPromptText("Masukkan jumlah stok");

        Button simpan = new Button("Simpan Produk");
        simpan.setStyle(
            "-fx-background-color: #173D70;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 25;"
        );

        simpan.setOnAction(event -> {

            String nama = namaProduk.getText().trim();
            String harga = hargaProduk.getText().trim();
            String stok = stokProduk.getText().trim();

            if (nama.isEmpty() ||
                harga.isEmpty() ||
                stok.isEmpty()) {

                Alert alert = new Alert(
                    Alert.AlertType.WARNING
                );

                alert.setTitle("Peringatan");
                alert.setHeaderText(null);
                alert.setContentText(
                    "Semua kolom harus diisi!"
                );

                alert.showAndWait();
                return;
            }

            try {
                double nilaiHarga = Double.parseDouble(harga);
                int jumlahStok = Integer.parseInt(stok);

                if (nilaiHarga <= 0 || jumlahStok < 0) {
                    throw new IllegalArgumentException();
                }

                Alert alert = new Alert(
                    Alert.AlertType.INFORMATION
                );

                alert.setTitle("Berhasil");
                alert.setHeaderText("Produk berhasil diproses");
                alert.setContentText(
                    "Nama: " + nama +
                    "\nHarga: Rp" + nilaiHarga +
                    "\nStok: " + jumlahStok
                );

                alert.showAndWait();

                namaProduk.clear();
                hargaProduk.clear();
                stokProduk.clear();

            } catch (NumberFormatException e) {

                Alert alert = new Alert(
                    Alert.AlertType.ERROR
                );

                alert.setTitle("Kesalahan Input");
                alert.setHeaderText(null);
                alert.setContentText(
                    "Harga dan stok harus berupa angka!"
                );

                alert.showAndWait();

            } catch (IllegalArgumentException e) {

                Alert alert = new Alert(
                    Alert.AlertType.ERROR
                );

                alert.setTitle("Input Tidak Valid");
                alert.setHeaderText(null);
                alert.setContentText(
                    "Harga harus lebih dari 0 dan stok tidak boleh negatif!"
                );

                alert.showAndWait();
            }
        });

        VBox form = new VBox(
            12,
            judul,
            new Label("Nama Produk"),
            namaProduk,
            new Label("Harga Produk"),
            hargaProduk,
            new Label("Jumlah Stok"),
            stokProduk,
            simpan
        );

        form.setPadding(new Insets(25));
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(400);
        form.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;"
        );

        VBox root = new VBox(12, logo, subtitle, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F7F9FC;");

        Scene scene = new Scene(root, 700, 550);

        stage.setTitle("STOKIFY - Manajemen UMKM");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
