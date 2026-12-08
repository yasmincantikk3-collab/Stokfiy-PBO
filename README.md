# Stokfiy — Smart Inventory & Sales Management UMKM

Aplikasi desktop berbasis **Java 17**, **JavaFX**, dan arsitektur **Model-View-Controller (MVC)** untuk membantu pelaku UMKM mengelola data produk, memantau stok barang, serta mencatat transaksi penjualan secara otomatis.

## Struktur Arsitektur MVC
```text
src/
├── main/java/com/mycompany/stokfiy/
│   ├── Main.java                       # Entry point aplikasi JavaFX
│   ├── model/
│   │   ├── ManajemenStok.java          # Logika bisnis inventaris & penjualan
│   │   ├── Produk.java                 # Entitas data & validasi produk
│   │   ├── Transaksi.java              # Entitas catatan transaksi
│   │   ├── Pengguna.java               # Superclass pengguna
│   │   └── Admin.java                  # Subclass admin
│   ├── view/
│   │   └── StokfiyView.java            # Antarmuka grafis (GUI JavaFX)
│   └── controller/
│       └── StokfiyController.java      # Penghubung event View dan Model
└── test/java/com/mycompany/stokfiy/
    └── ManajemenStokTest.java          # Unit Testing dengan JUnit 5