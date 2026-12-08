package com.mycompany.stokfiy.view;

import com.mycompany.stokfiy.model.Produk;
import com.mycompany.stokfiy.model.Transaksi;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Lapisan View (GUI JavaFX) untuk aplikasi Stokfiy.
 * Bertanggung jawab hanya pada komponen tampilan tanpa logika bisnis.
 */
public class StokfiyView {
    private static final String WARNA_UTAMA = "#163A70";
    private static final String WARNA_LATAR = "#F4F6FA";

    private final BorderPane root;
    private final TextField tfNamaProduk;
    private final TextField tfHargaProduk;
    private final TextField tfStokProduk;
    private final Button btnSimpanProduk;
    private final Button btnHapusProduk;

    private final ComboBox<String> cbPilihProduk;
    private final TextField tfJumlahBeli;
    private final Button btnProsesTransaksi;

    private final TableView<Produk> tabelProduk;
    private final TableView<Transaksi> tabelTransaksi;
    private final Label lblTotalPendapatan;

    /**
     * Membangun seluruh komponen antarmuka pengguna Stokfiy.
     */
    public StokfiyView() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: " + WARNA_LATAR + ";");
        root.setPadding(new Insets(20));

        VBox headerBox = new VBox(4);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(0, 0, 18, 0));
        Label lblJudul = new Label("STOKFIY");
        lblJudul.setFont(Font.font("System", FontWeight.BOLD, 28));
        lblJudul.setTextFill(Color.web(WARNA_UTAMA));
        Label lblSubjudul = new Label("Smart Inventory & Sales Management");
        lblSubjudul.setTextFill(Color.GRAY);
        headerBox.getChildren().addAll(lblJudul, lblSubjudul);
        root.setTop(headerBox);

        VBox panelKiri = new VBox(16);
        panelKiri.setPrefWidth(320);

        VBox cardProduk = buatCard();
        Label lblFormProduk = new Label("Kelola Produk");
        lblFormProduk.setFont(Font.font("System", FontWeight.BOLD, 16));

        tfNamaProduk = new TextField();
        tfNamaProduk.setPromptText("Masukkan nama produk");
        tfHargaProduk = new TextField();
        tfHargaProduk.setPromptText("Masukkan harga produk");
        tfStokProduk = new TextField();
        tfStokProduk.setPromptText("Masukkan jumlah stok");

        btnSimpanProduk = buatTombolUtama("Simpan Produk", WARNA_UTAMA);
        btnHapusProduk = buatTombolUtama("Hapus Produk Terpilih", "#C0392B");

        cardProduk.getChildren().addAll(
                lblFormProduk,
                new Label("Nama Produk"), tfNamaProduk,
                new Label("Harga Produk (Rp)"), tfHargaProduk,
                new Label("Jumlah Stok"), tfStokProduk,
                btnSimpanProduk, btnHapusProduk
        );

        VBox cardTransaksi = buatCard();
        Label lblFormTrx = new Label("Catat Penjualan");
        lblFormTrx.setFont(Font.font("System", FontWeight.BOLD, 16));

        cbPilihProduk = new ComboBox<>();
        cbPilihProduk.setPromptText("Pilih produk...");
        cbPilihProduk.setMaxWidth(Double.MAX_VALUE);

        tfJumlahBeli = new TextField();
        tfJumlahBeli.setPromptText("Jumlah unit terjual");

        btnProsesTransaksi = buatTombolUtama("Proses Transaksi", "#1E8449");

        cardTransaksi.getChildren().addAll(
                lblFormTrx,
                new Label("Produk"), cbPilihProduk,
                new Label("Jumlah Beli"), tfJumlahBeli,
                btnProsesTransaksi
        );

        panelKiri.getChildren().addAll(cardProduk, cardTransaksi);
        root.setLeft(panelKiri);

        VBox panelTengah = new VBox(16);
        panelTengah.setPadding(new Insets(0, 0, 0, 20));

        VBox cardTabelProduk = buatCard();
        Label lblDaftarProduk = new Label("Daftar Inventaris Produk");
        lblDaftarProduk.setFont(Font.font("System", FontWeight.BOLD, 16));
        tabelProduk = buatTabelProduk();
        cardTabelProduk.getChildren().addAll(lblDaftarProduk, tabelProduk);

        VBox cardTabelTrx = buatCard();
        HBox headerTrx = new HBox();
        headerTrx.setAlignment(Pos.CENTER_LEFT);
        Label lblRiwayatTrx = new Label("Riwayat Penjualan");
        lblRiwayatTrx.setFont(Font.font("System", FontWeight.BOLD, 16));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        lblTotalPendapatan = new Label("Total Pendapatan: Rp 0");
        lblTotalPendapatan.setFont(Font.font("System", FontWeight.BOLD, 14));
        lblTotalPendapatan.setTextFill(Color.web("#1E8449"));
        headerTrx.getChildren().addAll(lblRiwayatTrx, spacer, lblTotalPendapatan);

        tabelTransaksi = buatTabelTransaksi();
        cardTabelTrx.getChildren().addAll(headerTrx, tabelTransaksi);

        panelTengah.getChildren().addAll(cardTabelProduk, cardTabelTrx);
        root.setCenter(panelTengah);
    }

    private VBox buatCard() {
        VBox card = new VBox(8);
        card.setPadding(new Insets(16));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);");
        return card;
    }

    private Button buatTombolUtama(String teks, String warnaHex) {
        Button btn = new Button(teks);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPadding(new Insets(10));
        btn.setStyle("-fx-background-color: " + warnaHex + "; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    @SuppressWarnings("unchecked")
    private TableView<Produk> buatTabelProduk() {
        TableView<Produk> table = new TableView<>();
        table.setPrefHeight(210);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Produk, String> colKode = new TableColumn<>("Kode");
        colKode.setCellValueFactory(new PropertyValueFactory<>("kodeProduk"));

        TableColumn<Produk, String> colNama = new TableColumn<>("Nama Produk");
        colNama.setCellValueFactory(new PropertyValueFactory<>("namaProduk"));

        TableColumn<Produk, Double> colHarga = new TableColumn<>("Harga (Rp)");
        colHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));

        TableColumn<Produk, Integer> colStok = new TableColumn<>("Stok");
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        table.getColumns().addAll(colKode, colNama, colHarga, colStok);
        return table;
    }

    @SuppressWarnings("unchecked")
    private TableView<Transaksi> buatTabelTransaksi() {
        TableView<Transaksi> table = new TableView<>();
        table.setPrefHeight(210);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Transaksi, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idTransaksi"));

        TableColumn<Transaksi, String> colProduk = new TableColumn<>("Produk");
        colProduk.setCellValueFactory(new PropertyValueFactory<>("namaProduk"));

        TableColumn<Transaksi, Integer> colQty = new TableColumn<>("Qty");
        colQty.setCellValueFactory(new PropertyValueFactory<>("jumlahBeli"));

        TableColumn<Transaksi, Double> colTotal = new TableColumn<>("Total (Rp)");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));

        TableColumn<Transaksi, String> colWaktu = new TableColumn<>("Waktu");
        colWaktu.setCellValueFactory(new PropertyValueFactory<>("waktuTransaksi"));

        table.getColumns().addAll(colId, colProduk, colQty, colTotal, colWaktu);
        return table;
    }

    /**
     * Menampilkan dialog peringatan/informasi kepada pengguna.
     *
     * @param tipe  jenis alert (INFORMATION, WARNING, ERROR)
     * @param judul judul jendela dialog
     * @param pesan isi pesan yang ditampilkan
     */
    public void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    /** @return root layout BorderPane */
    public BorderPane getRoot() { return root; }
    /** @return field nama produk */
    public TextField getTfNamaProduk() { return tfNamaProduk; }
    /** @return field harga produk */
    public TextField getTfHargaProduk() { return tfHargaProduk; }
    /** @return field stok produk */
    public TextField getTfStokProduk() { return tfStokProduk; }
    /** @return tombol simpan produk */
    public Button getBtnSimpanProduk() { return btnSimpanProduk; }
    /** @return tombol hapus produk */
    public Button getBtnHapusProduk() { return btnHapusProduk; }
    /** @return combo box pilihan produk */
    public ComboBox<String> getCbPilihProduk() { return cbPilihProduk; }
    /** @return field jumlah beli */
    public TextField getTfJumlahBeli() { return tfJumlahBeli; }
    /** @return tombol proses transaksi */
    public Button getBtnProsesTransaksi() { return btnProsesTransaksi; }
    /** @return tabel produk */
    public TableView<Produk> getTabelProduk() { return tabelProduk; }
    /** @return tabel transaksi */
    public TableView<Transaksi> getTabelTransaksi() { return tabelTransaksi; }
    /** @return label total pendapatan */
    public Label getLblTotalPendapatan() { return lblTotalPendapatan; }
}