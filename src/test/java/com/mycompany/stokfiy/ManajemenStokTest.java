package com.mycompany.stokfiy;

import com.mycompany.stokfiy.model.ManajemenStok;
import com.mycompany.stokfiy.model.Produk;
import com.mycompany.stokfiy.model.Transaksi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pengujian unit untuk kelas ManajemenStok menggunakan JUnit 5.
 */
public class ManajemenStokTest {
    private ManajemenStok manajemenStok;

    @BeforeEach
    void setUp() {
        manajemenStok = new ManajemenStok();
    }

    @Test
    void testTambahProdukNormal() {
        Produk hasil = manajemenStok.tambahProduk("Kopi Susu", 15000.0, 20);

        assertNotNull(hasil);
        assertEquals("Kopi Susu", hasil.getNamaProduk());
        assertEquals(15000.0, hasil.getHarga(), 0.001);
        assertEquals(20, hasil.getStok());
        assertEquals(1, manajemenStok.getDaftarProduk().size());
    }

    @Test
    void testTambahProdukHargaNegatifMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> {
            manajemenStok.tambahProduk("Teh Tarik", -5000.0, 10);
        });
    }

    @Test
    void testTambahProdukDuplikatMelemparException() {
        manajemenStok.tambahProduk("Kopi Susu", 15000.0, 10);
        assertThrows(IllegalArgumentException.class, () -> {
            manajemenStok.tambahProduk("kopi susu", 16000.0, 5);
        });
    }

    @Test
    void testProsesPenjualanNormalDanBatasStok() {
        manajemenStok.tambahProduk("Matcha Latte", 20000.0, 5);

        Transaksi trx = manajemenStok.prosesPenjualan("Matcha Latte", 5);

        assertEquals(100000.0, trx.getTotalHarga(), 0.001);
        assertEquals(0, manajemenStok.cariProdukByNama("Matcha Latte").getStok());
        assertEquals(100000.0, manajemenStok.hitungTotalPendapatan(), 0.001);
    }

    @Test
    void testProsesPenjualanStokKurangMelemparException() {
        manajemenStok.tambahProduk("Americano", 12000.0, 3);

        assertThrows(IllegalArgumentException.class, () -> {
            manajemenStok.prosesPenjualan("Americano", 4);
        });
    }
}