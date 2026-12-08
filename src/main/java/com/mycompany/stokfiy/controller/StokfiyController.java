package com.mycompany.stokfiy.controller;

import com.mycompany.stokfiy.model.ManajemenStok;
import com.mycompany.stokfiy.model.Produk;
import com.mycompany.stokfiy.model.Transaksi;
import com.mycompany.stokfiy.view.StokfiyView;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

/**
 * Lapisan Controller yang menghubungkan interaksi pada StokfiyView
 * dengan logika bisnis pada ManajemenStok.
 */
public class StokfiyController {
    private final ManajemenStok model;
    private final StokfiyView view;

    /**
     * Menginisialisasi controller, memuat data awal, dan mendaftarkan event handler.
     *
     * @param model instance ManajemenStok
     * @param view  instance StokfiyView
     */
    public StokfiyController(ManajemenStok model, StokfiyView view) {
        this.model = model;
        this.view = view;
        muatDataAwal();
        pasangEventHandler();
        perbaruiTampilan();
    }

    private void muatDataAwal() {
        model.tambahProduk("Kopi Susu Gula Aren", 15000, 20);
        model.tambahProduk("Roti Bakar Cokelat", 12000, 15);
    }

    private void pasangEventHandler() {
        view.getBtnSimpanProduk().setOnAction(e -> tanganiSimpanProduk());
        view.getBtnHapusProduk().setOnAction(e -> tanganiHapusProduk());
        view.getBtnProsesTransaksi().setOnAction(e -> tanganiProsesTransaksi());
    }

    private void tanganiSimpanProduk() {
        String nama = view.getTfNamaProduk().getText().trim();
        String hargaText = view.getTfHargaProduk().getText().trim();
        String stokText = view.getTfStokProduk().getText().trim();

        if (nama.isEmpty() || hargaText.isEmpty() || stokText.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Semua kolom produk harus diisi!");
            return;
        }

        try {
            double harga = Double.parseDouble(hargaText);
            int stok = Integer.parseInt(stokText);

            Produk produk = model.tambahProduk(nama, harga, stok);
            perbaruiTampilan();
            bersihkanFormProduk();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                    "Produk berhasil disimpan:\nNama: " + produk.getNamaProduk() +
                    "\nHarga: Rp" + produk.getHarga() + "\nStok: " + produk.getStok());
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Input", "Harga dan stok harus berupa angka valid!");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Gagal", ex.getMessage());
        }
    }

    private void tanganiHapusProduk() {
        Produk terpilih = view.getTabelProduk().getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih produk pada tabel terlebih dahulu!");
            return;
        }
        model.hapusProduk(terpilih.getNamaProduk());
        perbaruiTampilan();
        view.tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil", "Produk '" + terpilih.getNamaProduk() + "' dihapus.");
    }

    private void tanganiProsesTransaksi() {
        String namaProduk = view.getCbPilihProduk().getValue();
        String jumlahText = view.getTfJumlahBeli().getText().trim();

        if (namaProduk == null || jumlahText.isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih produk dan masukkan jumlah beli!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);
            Transaksi trx = model.prosesPenjualan(namaProduk, jumlah);
            perbaruiTampilan();
            view.getTfJumlahBeli().clear();
            view.tampilkanAlert(Alert.AlertType.INFORMATION, "Transaksi Berhasil",
                    "ID: " + trx.getIdTransaksi() + "\nTotal Bayar: Rp" + trx.getTotalHarga());
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Input", "Jumlah beli harus berupa angka bulat!");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Transaksi Gagal", ex.getMessage());
        }
    }

    private void perbaruiTampilan() {
        view.getTabelProduk().setItems(FXCollections.observableArrayList(model.getDaftarProduk()));
        view.getTabelProduk().refresh();

        view.getTabelTransaksi().setItems(FXCollections.observableArrayList(model.getRiwayatTransaksi()));
        view.getTabelTransaksi().refresh();

        view.getCbPilihProduk().setItems(FXCollections.observableArrayList(
                model.getDaftarProduk().stream().map(Produk::getNamaProduk).toList()
        ));

        view.getLblTotalPendapatan().setText(String.format("Total Pendapatan: Rp %,.0f", model.hitungTotalPendapatan()));
    }

    private void bersihkanFormProduk() {
        view.getTfNamaProduk().clear();
        view.getTfHargaProduk().clear();
        view.getTfStokProduk().clear();
    }
}