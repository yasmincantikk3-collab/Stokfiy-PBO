package com.mycompany.stokfiy.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Merepresentasikan catatan transaksi penjualan pada aplikasi Stokfiy.
 */
public class Transaksi {
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final String idTransaksi;
    private final String namaProduk;
    private final int jumlahBeli;
    private final double totalHarga;
    private final String waktuTransaksi;

    /**
     * Membuat catatan transaksi baru.
     *
     * @param idTransaksi kode unik transaksi
     * @param namaProduk  nama produk yang terjual
     * @param jumlahBeli  kuantitas barang yang dibeli
     * @param totalHarga  total nilai pembayaran
     */
    public Transaksi(String idTransaksi, String namaProduk, int jumlahBeli, double totalHarga) {
        this.idTransaksi = idTransaksi;
        this.namaProduk = namaProduk;
        this.jumlahBeli = jumlahBeli;
        this.totalHarga = totalHarga;
        this.waktuTransaksi = LocalDateTime.now().format(FORMAT_WAKTU);
    }

    public String getIdTransaksi() { return idTransaksi; }
    public String getNamaProduk() { return namaProduk; }
    public int getJumlahBeli() { return jumlahBeli; }
    public double getTotalHarga() { return totalHarga; }
    public String getWaktuTransaksi() { return waktuTransaksi; }
}