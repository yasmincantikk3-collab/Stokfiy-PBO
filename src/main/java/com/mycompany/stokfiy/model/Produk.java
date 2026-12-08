package com.mycompany.stokfiy.model;

/**
 * Merepresentasikan entitas produk dalam sistem inventaris Stokfiy.
 */
public class Produk {
    private static final double HARGA_MINIMUM = 0.0;
    private static final int STOK_MINIMUM = 0;

    private String kodeProduk;
    private String namaProduk;
    private double harga;
    private int stok;

    /**
     * Membuat objek Produk baru dengan validasi nilai awal.
     *
     * @param kodeProduk kode unik produk
     * @param namaProduk nama produk (tidak boleh kosong)
     * @param harga      harga satuan produk (tidak boleh negatif)
     * @param stok       jumlah stok awal (tidak boleh negatif)
     * @throws IllegalArgumentException jika nama kosong, harga negatif, atau stok negatif
     */
    public Produk(String kodeProduk, String namaProduk, double harga, int stok) {
        if (namaProduk == null || namaProduk.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
        }
        if (harga < HARGA_MINIMUM) {
            throw new IllegalArgumentException("Harga produk tidak boleh negatif.");
        }
        if (stok < STOK_MINIMUM) {
            throw new IllegalArgumentException("Stok produk tidak boleh negatif.");
        }
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk.trim();
        this.harga = harga;
        this.stok = stok;
    }

    /** @return kode unik produk */
    public String getKodeProduk() { return kodeProduk; }

    /** @return nama produk */
    public String getNamaProduk() { return namaProduk; }

    /** @return harga satuan produk */
    public double getHarga() { return harga; }

    /** @return jumlah stok tersedia */
    public int getStok() { return stok; }

    /**
     * Mengubah nama produk.
     * @param namaProduk nama baru produk
     * @throws IllegalArgumentException jika nama kosong
     */
    public void setNamaProduk(String namaProduk) {
        if (namaProduk == null || namaProduk.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
        }
        this.namaProduk = namaProduk.trim();
    }

    /**
     * Mengubah harga produk.
     * @param harga harga baru (>= 0)
     * @throws IllegalArgumentException jika harga negatif
     */
    public void setHarga(double harga) {
        if (harga < HARGA_MINIMUM) {
            throw new IllegalArgumentException("Harga produk tidak boleh negatif.");
        }
        this.harga = harga;
    }

    /**
     * Mengubah jumlah stok produk.
     * @param stok jumlah stok baru (>= 0)
     * @throws IllegalArgumentException jika stok negatif
     */
    public void setStok(int stok) {
        if (stok < STOK_MINIMUM) {
            throw new IllegalArgumentException("Stok produk tidak boleh negatif.");
        }
        this.stok = stok;
    }
}