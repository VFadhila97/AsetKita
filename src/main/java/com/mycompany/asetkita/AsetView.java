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


public class AsetView {

    private static final int PADDING_UTAMA = 25;
    private static final int JARAK_ELEMEN = 15;
    private static final double LEBAR_INPUT = 250.0;
    private static final double TINGGI_TABEL = 220.0;

    private final VBox layoutUtama;
    private final TextField inputKode;
    private final TextField inputNama;
    private final ComboBox<String> comboKategori;
    private final TextField inputHarga;
    private final TextField inputKondisi;
    private final Label labelKeterangan;
    private final TextField inputKeterangan;
    private final Button tombolTambah;
    private final Button tombolReset;
    private final Button tombolHapus;
    private final TableView<Aset> tabelAset;
    private final Label labelTotalNilai;

    
    public AsetView() {
        Label judul = new Label("ASETKITA");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label subjudul = new Label("Sistem Manajemen Aset UMKM");
        VBox header = new VBox(4, judul, subjudul);
        header.setAlignment(Pos.CENTER);

        inputKode = buatTextField("Contoh: AST-01");
        inputNama = buatTextField("Contoh: Mesin Jahit / Laptop Kasir");

        comboKategori = new ComboBox<>();
        comboKategori.getItems().addAll("Aset Produksi", "Aset Operasional");
        comboKategori.setValue("Aset Produksi");
        comboKategori.setPrefWidth(LEBAR_INPUT);

        inputHarga = buatTextField("Contoh: 3500000");
        inputKondisi = buatTextField("Contoh: Baik");
        labelKeterangan = new Label("Jenis Produksi");
        inputKeterangan = buatTextField("Contoh: Produksi Tekstil");

        GridPane form = buatFormInput();

        tombolTambah = new Button("Tambah Aset");
        tombolReset = new Button("Reset Form");
        tombolHapus = new Button("Hapus Aset Terpilih");
        HBox panelTombol = new HBox(10, tombolTambah, tombolReset, tombolHapus);
        panelTombol.setAlignment(Pos.CENTER);

        tabelAset = buatTabelAset();

        labelTotalNilai = new Label("Total Nilai Aset: Rp0,00");
        labelTotalNilai.setStyle("-fx-font-weight: bold;");

        layoutUtama = new VBox(JARAK_ELEMEN, header, form, panelTombol, tabelAset, labelTotalNilai);
        layoutUtama.setAlignment(Pos.CENTER);
        layoutUtama.setPadding(new Insets(PADDING_UTAMA));
    }

    private GridPane buatFormInput() {
        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(15);
        form.setVgap(10);
        form.add(new Label("Kode Aset"), 0, 0);
        form.add(inputKode, 1, 0);
        form.add(new Label("Nama Aset"), 0, 1);
        form.add(inputNama, 1, 1);
        form.add(new Label("Kategori Aset"), 0, 2);
        form.add(comboKategori, 1, 2);
        form.add(new Label("Harga Perolehan (Rp)"), 0, 3);
        form.add(inputHarga, 1, 3);
        form.add(new Label("Kondisi Aset"), 0, 4);
        form.add(inputKondisi, 1, 4);
        form.add(labelKeterangan, 0, 5);
        form.add(inputKeterangan, 1, 5);
        return form;
    }

    private TextField buatTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(LEBAR_INPUT);
        return field;
    }

    private TableView<Aset> buatTabelAset() {
        TableView<Aset> tabel = new TableView<>();
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabel.setPrefHeight(TINGGI_TABEL);

        TableColumn<Aset, String> kolKode = new TableColumn<>("Kode");
        kolKode.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKodeAset()));

        TableColumn<Aset, String> kolNama = new TableColumn<>("Nama Aset");
        kolNama.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNamaAset()));

        TableColumn<Aset, String> kolKategori = new TableColumn<>("Kategori");
        kolKategori.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getJenisAset()));

        TableColumn<Aset, String> kolHarga = new TableColumn<>("Harga Perolehan");
        kolHarga.setCellValueFactory(d -> new SimpleStringProperty(
                "Rp" + String.format("%,.2f", d.getValue().getHargaPerolehan())));

        TableColumn<Aset, String> kolKondisi = new TableColumn<>("Kondisi");
        kolKondisi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKondisi()));

        TableColumn<Aset, String> kolDetail = new TableColumn<>("Spesifikasi");
        kolDetail.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategoriDetail()));

        tabel.getColumns().setAll(List.of(kolKode, kolNama, kolKategori, kolHarga, kolKondisi, kolDetail));
        return tabel;
    }

    
    public void bersihkanForm() {
        inputKode.clear();
        inputNama.clear();
        comboKategori.setValue("Aset Produksi");
        inputHarga.clear();
        inputKondisi.clear();
        labelKeterangan.setText("Jenis Produksi");
        inputKeterangan.setPromptText("Contoh: Produksi Tekstil");
        inputKeterangan.clear();
        inputKode.requestFocus();
    }

    public void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public VBox getLayoutUtama() { return layoutUtama; }
    public TextField getInputKode() { return inputKode; }
    public TextField getInputNama() { return inputNama; }
    public ComboBox<String> getComboKategori() { return comboKategori; }
    public TextField getInputHarga() { return inputHarga; }
    public TextField getInputKondisi() { return inputKondisi; }
    public Label getLabelKeterangan() { return labelKeterangan; }
    public TextField getInputKeterangan() { return inputKeterangan; }
    public Button getTombolTambah() { return tombolTambah; }
    public Button getTombolReset() { return tombolReset; }
    public Button getTombolHapus() { return tombolHapus; }
    public TableView<Aset> getTabelAset() { return tabelAset; }
    public Label getLabelTotalNilai() { return labelTotalNilai; }
}