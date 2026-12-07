package com.mycompany.asetkita;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Kelas View utama berbasis JavaFX untuk aplikasi AsetKita.
 * Hanya bertanggung jawab menyusun tata letak visual dan meneruskan interaksi pengguna ke Controller.
 */
public class AsetKitaGUI extends Application {

    private static final int LEBAR_JENDELA = 750;
    private static final int TINGGI_JENDELA = 620;
    private static final int JARAK_ELEMEN = 15;
    private static final int PADDING_UTAMA = 25;

    private final AsetController controller = new AsetController();

    private TextField inputKode;
    private TextField inputNama;
    private TextField inputHarga;
    private TextField inputKondisi;
    private TextField inputJenis;
    private TableView<Aset> tabelAset;
    private Label labelTotalNilai;

    /**
     * Titik masuk utama antarmuka JavaFX.
     *
     * @param stage jendela utama aplikasi
     */
    @Override
    public void start(Stage stage) {
        Label judul = new Label("ASETKITA");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label subjudul = new Label("Sistem Manajemen Aset UMKM");

        VBox header = new VBox(4, judul, subjudul);
        header.setAlignment(Pos.CENTER);

        GridPane form = buatFormInput();
        HBox panelTombol = buatPanelTombol();
        tabelAset = buatTabelAset();

        labelTotalNilai = new Label(controller.getRingkasanTotalNilai());
        labelTotalNilai.setStyle("-fx-font-weight: bold;");

        VBox layoutUtama = new VBox(JARAK_ELEMEN, header, form, panelTombol, tabelAset, labelTotalNilai);
        layoutUtama.setAlignment(Pos.CENTER);
        layoutUtama.setPadding(new Insets(PADDING_UTAMA));

        Scene scene = new Scene(layoutUtama, LEBAR_JENDELA, TINGGI_JENDELA);
        stage.setTitle("AsetKita - Manajemen Aset UMKM");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Menyusun formulir input data aset menggunakan GridPane.
     *
     * @return wadah {@link GridPane} berisi label dan kolom teks
     */
    private GridPane buatFormInput() {
        inputKode = buatTextField("Contoh: AST-01");
        inputNama = buatTextField("Contoh: Mesin Jahit Industri");
        inputHarga = buatTextField("Contoh: 3500000");
        inputKondisi = buatTextField("Contoh: Baik");
        inputJenis = buatTextField("Contoh: Produksi Tekstil");

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(15);
        form.setVgap(10);

        form.add(new Label("Kode Aset"), 0, 0);
        form.add(inputKode, 1, 0);
        form.add(new Label("Nama Aset"), 0, 1);
        form.add(inputNama, 1, 1);
        form.add(new Label("Harga Perolehan (Rp)"), 0, 2);
        form.add(inputHarga, 1, 2);
        form.add(new Label("Kondisi Aset"), 0, 3);
        form.add(inputKondisi, 1, 3);
        form.add(new Label("Jenis Produksi"), 0, 4);
        form.add(inputJenis, 1, 4);

        return form;
    }

    /**
     * Menyusun tombol aksi dan menghubungkannya ke method pada Controller.
     *
     * @return wadah {@link HBox} berisi tombol aksi
     */
    private HBox buatPanelTombol() {
        Button tombolTambah = new Button("Tambah Aset");
        Button tombolReset = new Button("Reset Form");
        Button tombolHapus = new Button("Hapus Aset Terpilih");

        tombolTambah.setOnAction(event -> tanganiTambahAset());
        tombolReset.setOnAction(event -> bersihkanForm());
        tombolHapus.setOnAction(event -> tanganiHapusAset());

        HBox panel = new HBox(10, tombolTambah, tombolReset, tombolHapus);
        panel.setAlignment(Pos.CENTER);
        return panel;
    }

    /**
     * Membangun komponen TableView untuk menampilkan daftar aset secara dinamis.
     *
     * @return komponen {@link TableView} yang terikat dengan data Controller
     */
    private TableView<Aset> buatTabelAset() {
        TableView<Aset> tabel = new TableView<>();
        tabel.setItems(controller.getObservableDaftarAset());
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setPrefHeight(220);

        TableColumn<Aset, String> kolKode = new TableColumn<>("Kode");
        kolKode.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKodeAset()));

        TableColumn<Aset, String> kolNama = new TableColumn<>("Nama Aset");
        kolNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNamaAset()));

        TableColumn<Aset, String> kolHarga = new TableColumn<>("Harga Perolehan");
        kolHarga.setCellValueFactory(data -> new SimpleStringProperty(
                "Rp" + String.format("%,.2f", data.getValue().getHargaPerolehan())
        ));

        TableColumn<Aset, String> kolKondisi = new TableColumn<>("Kondisi");
        kolKondisi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKondisi()));

        TableColumn<Aset, String> kolKategori = new TableColumn<>("Jenis Produksi");
        kolKategori.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKategoriDetail()));

        tabel.getColumns().addAll(kolKode, kolNama, kolHarga, kolKondisi, kolKategori);
        return tabel;
    }

    /**
     * Menangani aksi penambahan aset dan menampilkan dialog umpan balik.
     */
    private void tanganiTambahAset() {
        try {
            controller.prosesTambahAset(
                    inputKode.getText(),
                    inputNama.getText(),
                    inputHarga.getText(),
                    inputKondisi.getText(),
                    inputJenis.getText()
            );
            perbaruiRingkasan();
            tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil ditambahkan!");
            bersihkanForm();
        } catch (NumberFormatException e) {
            tampilkanAlert(AlertType.ERROR, "Kesalahan Format", "Harga perolehan harus berupa angka yang valid!");
        } catch (IllegalArgumentException e) {
            tampilkanAlert(AlertType.WARNING, "Peringatan Input", e.getMessage());
        }
    }

    /**
     * Menangani aksi penghapusan aset yang dipilih di tabel.
     */
    private void tanganiHapusAset() {
        try {
            Aset terpilih = tabelAset.getSelectionModel().getSelectedItem();
            controller.prosesHapusAset(terpilih);
            perbaruiRingkasan();
            tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil dihapus.");
        } catch (IllegalArgumentException e) {
            tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
        }
    }

    /**
     * Membuat komponen TextField dengan prompt teks dan lebar seragam.
     */
    private TextField buatTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(250);
        return field;
    }

    /**
     * Mengosongkan seluruh kolom input pada formulir.
     */
    private void bersihkanForm() {
        inputKode.clear();
        inputNama.clear();
        inputHarga.clear();
        inputKondisi.clear();
        inputJenis.clear();
        inputKode.requestFocus();
    }

    /**
     * Memperbarui teks total nilai aset di bagian bawah layar.
     */
    private void perbaruiRingkasan() {
        labelTotalNilai.setText(controller.getRingkasanTotalNilai());
    }

    /**
     * Helper method untuk menampilkan pop-up Alert secara seragam.
     */
    private void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    /**
     * Meluncurkan aplikasi JavaFX.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        launch(args);
    }
}