package com.mycompany.asetkita;

import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

// Lapisan View (MVC): murni menyusun komponen visual JavaFX tanpa logika bisnis
public class AsetView {

    private static final int PADDING_UTAMA = 20;
    private static final int JARAK_ELEMEN = 12;
    private static final double LEBAR_INPUT = 260.0;
    private static final double TINGGI_TABEL = 230.0;

    private final VBox layoutUtama;
    private final TextField inputKode;
    private final TextField inputNama;
    private final ComboBox<String> comboKategori;
    private final TextField inputHarga;
    private final TextField inputJumlah;
    private final ComboBox<String> comboKondisi;
    private final TextField inputKeterangan;
    private final Button tombolTambah;
    private final Button tombolUpdate;
    private final Button tombolReset;
    private final Button tombolHapus;
    private final TableView<Aset> tabelAset;
    private final Label labelTotalNilai;

    // Konstruktor yang merakit header, form input, tombol aksi, tabel, dan label total
    public AsetView() {
        Label judul = new Label("ASETKITA");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label subjudul = new Label("Sistem Manajemen Aset UMKM");
        VBox header = new VBox(4, judul, subjudul);
        header.setAlignment(Pos.CENTER);

        inputKode = buatTextField("Contoh: AST007");
        inputNama = buatTextField("Contoh: Mesin Espresso / Laptop");

        comboKategori = new ComboBox<>();
        comboKategori.getItems().addAll(
                "Peralatan Produksi",
                "Furnitur dan Perlengkapan",
                "Perangkat Elektronik dan IT",
                "Peralatan Pendingin",
                "Peralatan Kebersihan",
                "Kendaraan Operasional"
        );
        comboKategori.setValue("Peralatan Produksi");
        comboKategori.setPrefWidth(LEBAR_INPUT);

        inputHarga = buatTextField("Contoh: 4500000");
        inputJumlah = buatTextField("Contoh: 1");

        comboKondisi = new ComboBox<>();
        comboKondisi.getItems().addAll("Baik", "Rusak Ringan", "Rusak Berat");
        comboKondisi.setValue("Baik");
        comboKondisi.setPrefWidth(LEBAR_INPUT);

        inputKeterangan = buatTextField("Opsional (misal: Merek / Catatan)");

        GridPane form = buatFormInput();

        tombolTambah = new Button("Tambah Aset");
        tombolUpdate = new Button("Update Aset");
        tombolReset = new Button("Reset Form");
        tombolHapus = new Button("Hapus Aset Terpilih");
        HBox panelTombol = new HBox(10, tombolTambah, tombolUpdate, tombolReset, tombolHapus);
        panelTombol.setAlignment(Pos.CENTER);

        tabelAset = buatTabelAset();

        labelTotalNilai = new Label("Total Nilai Aset: Rp0,00");
        labelTotalNilai.setStyle("-fx-font-weight: bold;");

        layoutUtama = new VBox(JARAK_ELEMEN, header, form, panelTombol, tabelAset, labelTotalNilai);
        layoutUtama.setAlignment(Pos.CENTER);
        layoutUtama.setPadding(new Insets(PADDING_UTAMA));
    }

    // Menyusun tata letak formulir input menggunakan GridPane
    private GridPane buatFormInput() {
        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(15);
        form.setVgap(8);
        form.add(new Label("Kode Aset"), 0, 0);
        form.add(inputKode, 1, 0);
        form.add(new Label("Nama Aset"), 0, 1);
        form.add(inputNama, 1, 1);
        form.add(new Label("Kategori Aset"), 0, 2);
        form.add(comboKategori, 1, 2);
        form.add(new Label("Harga (Rp)"), 0, 3);
        form.add(inputHarga, 1, 3);
        form.add(new Label("Jumlah (Unit)"), 0, 4);
        form.add(inputJumlah, 1, 4);
        form.add(new Label("Kondisi Aset"), 0, 5);
        form.add(comboKondisi, 1, 5);
        form.add(new Label("Keterangan"), 0, 6);
        form.add(inputKeterangan, 1, 6);
        return form;
    }

    // Helper untuk membuat TextField dengan ukuran seragam
    private TextField buatTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(LEBAR_INPUT);
        return field;
    }

    // Membuat komponen TableView beserta mapping kolom data Aset
    private TableView<Aset> buatTabelAset() {
        TableView<Aset> tabel = new TableView<>();
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabel.setPrefHeight(TINGGI_TABEL);

        TableColumn<Aset, String> kolKode = new TableColumn<>("Kode");
        kolKode.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKodeAset()));

        TableColumn<Aset, String> kolNama = new TableColumn<>("Nama Aset");
        kolNama.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNamaAset()));

        TableColumn<Aset, String> kolKategori = new TableColumn<>("Kategori");
        kolKategori.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategori()));

        TableColumn<Aset, String> kolHarga = new TableColumn<>("Harga");
        kolHarga.setCellValueFactory(d -> new SimpleStringProperty(
                "Rp" + String.format("%,.2f", d.getValue().getHarga())));

        TableColumn<Aset, String> kolJumlah = new TableColumn<>("Jumlah");
        kolJumlah.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getJumlah())));

        TableColumn<Aset, String> kolKondisi = new TableColumn<>("Kondisi");
        kolKondisi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKondisi()));

        TableColumn<Aset, String> kolKet = new TableColumn<>("Keterangan");
        kolKet.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKeterangan()));

        tabel.getColumns().setAll(List.of(kolKode, kolNama, kolKategori, kolHarga, kolJumlah, kolKondisi, kolKet));
        return tabel;
    }

    // Mengisi form dengan data baris yang dipilih di tabel untuk diedit
    public void isiFormDariAset(Aset aset) {
        if (aset == null) {
            return;
        }
        inputKode.setText(aset.getKodeAset());
        inputKode.setDisable(true);
        inputNama.setText(aset.getNamaAset());
        comboKategori.setValue(aset.getKategori());
        inputHarga.setText(String.format("%.0f", aset.getHarga()));
        inputJumlah.setText(String.valueOf(aset.getJumlah()));
        comboKondisi.setValue(aset.getKondisi());
        inputKeterangan.setText("-".equals(aset.getKeterangan()) ? "" : aset.getKeterangan());
    }

    // Mengosongkan seluruh input form, membuka kunci kode, dan menghapus seleksi tabel
    public void bersihkanForm() {
        inputKode.clear();
        inputKode.setDisable(false);
        inputNama.clear();
        comboKategori.setValue("Peralatan Produksi");
        inputHarga.clear();
        inputJumlah.clear();
        comboKondisi.setValue("Baik");
        inputKeterangan.clear();
        tabelAset.getSelectionModel().clearSelection();
        inputKode.requestFocus();
    }

    // Helper untuk menampilkan pop-up Alert (Information, Warning, Error)
    public void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Getter komponen UI agar dapat diakses dan dikendalikan oleh Controller
    public VBox getLayoutUtama() { return layoutUtama; }
    public TextField getInputKode() { return inputKode; }
    public TextField getInputNama() { return inputNama; }
    public ComboBox<String> getComboKategori() { return comboKategori; }
    public TextField getInputHarga() { return inputHarga; }
    public TextField getInputJumlah() { return inputJumlah; }
    public ComboBox<String> getComboKondisi() { return comboKondisi; }
    public TextField getInputKeterangan() { return inputKeterangan; }
    public Button getTombolTambah() { return tombolTambah; }
    public Button getTombolUpdate() { return tombolUpdate; }
    public Button getTombolReset() { return tombolReset; }
    public Button getTombolHapus() { return tombolHapus; }
    public TableView<Aset> getTabelAset() { return tabelAset; }
    public Label getLabelTotalNilai() { return labelTotalNilai; }
}