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
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

// Lapisan View (MVC): tata letak dua panel (Form di kiri, Tabel besar di kanan)
public class AsetView {

    private static final int PADDING_UTAMA = 22;
    private static final int JARAK_ELEMEN = 16;
    private static final double LEBAR_INPUT = 240.0;
    private static final double TINGGI_BARIS_TABEL = 36.0;

    // Konstanta palet warna & tipografi (Soft Slate & Teal)
    private static final String STYLE_LATAR_UTAMA = "-fx-background-color: #F4F7F6;";
    private static final String STYLE_KARTU_PANEL = "-fx-background-color: #FFFFFF; -fx-background-radius: 10; "
            + "-fx-border-color: #DCE4E2; -fx-border-radius: 10; -fx-padding: 18;";
    private static final String STYLE_INPUT = "-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; "
            + "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 7 10; "
            + "-fx-font-size: 13px; -fx-text-fill: #1E293B;";
    private static final String STYLE_LABEL_FORM = "-fx-text-fill: #334155; -fx-font-weight: bold; -fx-font-size: 13px;";
    private static final String STYLE_TABEL = "-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; "
            + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 13.5px;";
    private static final String STYLE_TOTAL_BOX = "-fx-background-color: #E6F2F0; -fx-text-fill: #1E3A3A; "
            + "-fx-font-size: 15px; -fx-font-weight: bold; -fx-padding: 12 20; "
            + "-fx-background-radius: 8; -fx-border-color: #B8D8D4; -fx-border-radius: 8;";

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

    // Konstruktor yang merakit header, panel kiri (form & tombol), dan panel kanan (tabel & total)
    public AsetView() {
        Label judul = new Label("ASETKITA");
        judul.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1E3A3A;");
        Label subjudul = new Label("Sistem Manajemen Aset UMKM");
        subjudul.setStyle("-fx-font-size: 13.5px; -fx-text-fill: #5C7270;");
        VBox header = new VBox(3, judul, subjudul);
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
        comboKategori.setStyle(STYLE_INPUT);

        inputHarga = buatTextField("Contoh: 4500000");
        inputJumlah = buatTextField("Contoh: 1");

        comboKondisi = new ComboBox<>();
        comboKondisi.getItems().addAll("Baik", "Rusak Ringan", "Rusak Berat");
        comboKondisi.setValue("Baik");
        comboKondisi.setPrefWidth(LEBAR_INPUT);
        comboKondisi.setStyle(STYLE_INPUT);

        inputKeterangan = buatTextField("Opsional (misal: Merek / Catatan)");

        Label judulForm = new Label("Form Data Aset");
        judulForm.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1E3A3A;");
        GridPane form = buatFormInput();

        tombolTambah = buatTombol("Tambah Aset", "#2A7B76", "#FFFFFF");
        tombolUpdate = buatTombol("Update Aset", "#3B6E8C", "#FFFFFF");
        tombolReset = buatTombol("Reset Form", "#E2E8F0", "#334155");
        tombolHapus = buatTombol("Hapus Terpilih", "#C85A53", "#FFFFFF");

        HBox barisTombol1 = new HBox(10, tombolTambah, tombolUpdate);
        barisTombol1.setAlignment(Pos.CENTER);
        HBox barisTombol2 = new HBox(10, tombolReset, tombolHapus);
        barisTombol2.setAlignment(Pos.CENTER);
        VBox panelTombol = new VBox(8, barisTombol1, barisTombol2);
        panelTombol.setPadding(new Insets(6, 0, 0, 0));

        VBox panelKiri = new VBox(12, judulForm, form, panelTombol);
        panelKiri.setStyle(STYLE_KARTU_PANEL);
        panelKiri.setAlignment(Pos.TOP_CENTER);
        panelKiri.setMinWidth(415);

        Label judulTabel = new Label("Daftar Aset Terdaftar (Klik baris untuk mengedit)");
        judulTabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1E3A3A;");

        tabelAset = buatTabelAset();
        VBox.setVgrow(tabelAset, Priority.ALWAYS);

        labelTotalNilai = new Label("Total Nilai Aset: Rp0,00");
        labelTotalNilai.setStyle(STYLE_TOTAL_BOX);
        labelTotalNilai.setMaxWidth(Double.MAX_VALUE);
        labelTotalNilai.setAlignment(Pos.CENTER);

        VBox panelKanan = new VBox(12, judulTabel, tabelAset, labelTotalNilai);
        panelKanan.setStyle(STYLE_KARTU_PANEL);
        HBox.setHgrow(panelKanan, Priority.ALWAYS);

        HBox kontenUtama = new HBox(18, panelKiri, panelKanan);
        VBox.setVgrow(kontenUtama, Priority.ALWAYS);

        layoutUtama = new VBox(JARAK_ELEMEN, header, kontenUtama);
        layoutUtama.setPadding(new Insets(PADDING_UTAMA));
        layoutUtama.setStyle(STYLE_LATAR_UTAMA);
    }

    // Menyusun tata letak formulir input menggunakan GridPane
    private GridPane buatFormInput() {
        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(14);
        form.setVgap(10);

        form.add(buatLabelForm("Kode Aset"), 0, 0);
        form.add(inputKode, 1, 0);
        form.add(buatLabelForm("Nama Aset"), 0, 1);
        form.add(inputNama, 1, 1);
        form.add(buatLabelForm("Kategori Aset"), 0, 2);
        form.add(comboKategori, 1, 2);
        form.add(buatLabelForm("Harga (Rp)"), 0, 3);
        form.add(inputHarga, 1, 3);
        form.add(buatLabelForm("Jumlah (Unit)"), 0, 4);
        form.add(inputJumlah, 1, 4);
        form.add(buatLabelForm("Kondisi Aset"), 0, 5);
        form.add(comboKondisi, 1, 5);
        form.add(buatLabelForm("Keterangan"), 0, 6);
        form.add(inputKeterangan, 1, 6);
        return form;
    }

    // Helper untuk membuat label form dengan warna teks lembut namun kontras
    private Label buatLabelForm(String teks) {
        Label label = new Label(teks);
        label.setStyle(STYLE_LABEL_FORM);
        return label;
    }

    // Helper untuk membuat TextField dengan ukuran dan border yang rapi
    private TextField buatTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(LEBAR_INPUT);
        field.setStyle(STYLE_INPUT);
        return field;
    }

    // Helper untuk membuat tombol aksi dengan lebar seragam dan warna kontras
    private Button buatTombol(String teks, String warnaLatar, String warnaTeks) {
        Button tombol = new Button(teks);
        tombol.setPrefWidth(175);
        tombol.setStyle("-fx-background-color: " + warnaLatar + "; -fx-text-fill: " + warnaTeks + "; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 9 14; "
                + "-fx-background-radius: 6; -fx-cursor: hand;");
        return tombol;
    }

    // Membuat komponen TableView besar dengan proporsi lebar kolom dan tinggi baris yang lega
    private TableView<Aset> buatTabelAset() {
        TableView<Aset> tabel = new TableView<>();
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabel.setFixedCellSize(TINGGI_BARIS_TABEL);
        tabel.setPrefHeight(360);
        tabel.setStyle(STYLE_TABEL);

        TableColumn<Aset, String> kolKode = new TableColumn<>("Kode");
        kolKode.setPrefWidth(85);
        kolKode.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKodeAset()));

        TableColumn<Aset, String> kolNama = new TableColumn<>("Nama Aset");
        kolNama.setPrefWidth(160);
        kolNama.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNamaAset()));

        TableColumn<Aset, String> kolKategori = new TableColumn<>("Kategori");
        kolKategori.setPrefWidth(175);
        kolKategori.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKategori()));

        TableColumn<Aset, String> kolHarga = new TableColumn<>("Harga");
        kolHarga.setPrefWidth(135);
        kolHarga.setCellValueFactory(d -> new SimpleStringProperty(
                "Rp" + String.format("%,.2f", d.getValue().getHarga())));

        TableColumn<Aset, String> kolJumlah = new TableColumn<>("Jumlah");
        kolJumlah.setPrefWidth(75);
        kolJumlah.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getJumlah())));

        TableColumn<Aset, String> kolKondisi = new TableColumn<>("Kondisi");
        kolKondisi.setPrefWidth(110);
        kolKondisi.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getKondisi()));

        TableColumn<Aset, String> kolKet = new TableColumn<>("Keterangan");
        kolKet.setPrefWidth(160);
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