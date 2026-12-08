package com.mycompany.stokfiy.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mengelola daftar produk, perubahan stok, serta pencatatan transaksi penjualan.
 */
public class ManajemenStok {
    private static final int JUMLAH_BELI_MINIMUM = 1;
    private static final String PREFIX_PRODUK = "PRD-";
    private static final String PREFIX_TRANSAKSI = "TRX-";

    private final List<Produk> daftarProduk;
    private final List<Transaksi> riwayatTransaksi;
    private int urutanProduk;
    private int urutanTransaksi;

    /**
     * Menginisialisasi sistem manajemen stok kosong.
     */
    public ManajemenStok() {
        this.daftarProduk = new ArrayList<>();
        this.riwayatTransaksi = new ArrayList<>();
        this.urutanProduk = 1;
        this.urutanTransaksi = 1;
    }

    /**
     * Menambahkan produk baru ke inventaris.
     *
     * @param namaProduk nama produk
     * @param harga      harga satuan produk
     * @param stok       stok awal produk
     * @return objek Produk yang berhasil ditambahkan
     * @throws IllegalArgumentException jika input tidak valid atau produk sudah terdaftar
     */
    public Produk tambahProduk(String namaProduk, double harga, int stok) {
        if (cariProdukByNama(namaProduk) != null) {
            throw new IllegalArgumentException("Produk dengan nama '" + namaProduk + "' sudah ada.");
        }
        String kode = String.format("%s%03d", PREFIX_PRODUK, urutanProduk++);
        Produk produkBaru = new Produk(kode, namaProduk, harga, stok);
        daftarProduk.add(produkBaru);
        return produkBaru;
    }

    /**
     * Mencari produk berdasarkan nama (tidak peka huruf besar/kecil).
     *
     * @param namaProduk nama produk yang dicari
     * @return objek Produk jika ditemukan, atau null jika tidak ditemukan
     */
    public Produk cariProdukByNama(String namaProduk) {
        if (namaProduk == null) return null;
        for (Produk p : daftarProduk) {
            if (p.getNamaProduk().equalsIgnoreCase(namaProduk.trim())) {
                return p;
            }
        }
        return null;
    }

    /**
     * Menambah stok produk yang sudah ada.
     *
     * @param namaProduk   nama produk
     * @param tambahanStok jumlah stok yang ditambahkan (minimal 1)
     * @throws IllegalArgumentException jika produk tidak ditemukan atau tambahan stok <= 0
     */
    public void restokProduk(String namaProduk, int tambahanStok) {
        if (tambahanStok < JUMLAH_BELI_MINIMUM) {
            throw new IllegalArgumentException("Tambahan stok minimal 1 unit.");
        }
        Produk produk = cariProdukByNama(namaProduk);
        if (produk == null) {
            throw new IllegalArgumentException("Produk tidak ditemukan.");
        }
        produk.setStok(produk.getStok() + tambahanStok);
    }

    /**
     * Menghapus produk dari inventaris berdasarkan nama.
     *
     * @param namaProduk nama produk yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean hapusProduk(String namaProduk) {
        Produk produk = cariProdukByNama(namaProduk);
        if (produk != null) {
            return daftarProduk.remove(produk);
        }
        return false;
    }

    /**
     * Memproses transaksi penjualan dan mengurangi stok produk secara otomatis.
     *
     * @param namaProduk nama produk yang dibeli
     * @param jumlahBeli kuantitas pembelian
     * @return objek Transaksi yang tercatat
     * @throws IllegalArgumentException jika produk tidak ada, jumlah <= 0, atau stok tidak mencukupi
     */
    public Transaksi prosesPenjualan(String namaProduk, int jumlahBeli) {
        if (jumlahBeli < JUMLAH_BELI_MINIMUM) {
            throw new IllegalArgumentException("Jumlah pembelian minimal 1 unit.");
        }
        Produk produk = cariProdukByNama(namaProduk);
        if (produk == null) {
            throw new IllegalArgumentException("Produk '" + namaProduk + "' tidak ditemukan.");
        }
        if (produk.getStok() < jumlahBeli) {
            throw new IllegalArgumentException("Stok tidak mencukupi! Sisa stok: " + produk.getStok());
        }

        produk.setStok(produk.getStok() - jumlahBeli);
        double totalHarga = produk.getHarga() * jumlahBeli;
        String idTrx = String.format("%s%03d", PREFIX_TRANSAKSI, urutanTransaksi++);

        Transaksi transaksi = new Transaksi(idTrx, produk.getNamaProduk(), jumlahBeli, totalHarga);
        riwayatTransaksi.add(transaksi);
        return transaksi;
    }

    /**
     * Menghitung total seluruh pendapatan dari transaksi yang tercatat.
     *
     * @return total pendapatan (Rupiah)
     */
    public double hitungTotalPendapatan() {
        double total = 0.0;
        for (Transaksi t : riwayatTransaksi) {
            total += t.getTotalHarga();
        }
        return total;
    }

    /** @return daftar produk (read-only) */
    public List<Produk> getDaftarProduk() {
        return Collections.unmodifiableList(daftarProduk);
    }

    /** @return riwayat transaksi (read-only) */
    public List<Transaksi> getRiwayatTransaksi() {
        return Collections.unmodifiableList(riwayatTransaksi);
    }
}