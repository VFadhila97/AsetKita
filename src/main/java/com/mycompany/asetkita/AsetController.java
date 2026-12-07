package com.mycompany.asetkita;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert.AlertType;

// Lapisan Controller (MVC): menghubungkan aksi pengguna di View dengan Model KelolaAset
public class AsetController {

    private final KelolaAset pengelola;
    private final ObservableList<Aset> observableDaftarAset;
    private AsetView view;

    // Konstruktor tanpa View (digunakan untuk pengujian JUnit 5)
    public AsetController() {
        this.pengelola = new KelolaAset();
        this.observableDaftarAset = FXCollections.observableArrayList();
    }

    // Konstruktor utama yang menghubungkan View, memuat data awal, dan mengaktifkan tombol
    public AsetController(AsetView view) {
        this();
        this.view = view;
        this.view.getTabelAset().setItems(observableDaftarAset);
        muatDataAwalUmkm();
        this.view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
        initController();
    }

    // Mengisi contoh data awal (dummy data) dari 6 kategori aset UMKM
    private void muatDataAwalUmkm() {
        prosesTambahAset("AST001", "Mesin Espresso", "Peralatan Produksi", "8500000", "1", "Baik", "Mesin kopi utama");
        prosesTambahAset("AST002", "Meja Kasir", "Furnitur dan Perlengkapan", "1500000", "1", "Baik", "Area kasir depan");
        prosesTambahAset("AST003", "Laptop", "Perangkat Elektronik dan IT", "6500000", "1", "Baik", "Administrasi & POS");
        prosesTambahAset("AST004", "Kulkas", "Peralatan Pendingin", "3200000", "1", "Baik", "Penyimpanan bahan");
        prosesTambahAset("AST005", "Vacuum Cleaner", "Peralatan Kebersihan", "950000", "1", "Baik", "Kebersihan harian");
        prosesTambahAset("AST006", "Sepeda Motor Operasional", "Kendaraan Operasional", "14000000", "1", "Baik", "Pengiriman pesanan");
    }

    // Mendaftarkan event handling (setOnAction) pada seluruh tombol di View
    private void initController() {
        view.getTombolTambah().setOnAction(e -> tanganiTambahAset());
        view.getTombolReset().setOnAction(e -> view.bersihkanForm());
        view.getTombolHapus().setOnAction(e -> tanganiHapusAset());
    }

    // Menangani klik tombol Tambah Aset beserta try-catch error handling
    private void tanganiTambahAset() {
        try {
            prosesTambahAset(
                view.getInputKode().getText(),
                view.getInputNama().getText(),
                view.getComboKategori().getValue(),
                view.getInputHarga().getText(),
                view.getInputJumlah().getText(),
                view.getComboKondisi().getValue(),
                view.getInputKeterangan().getText()
            );
            view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
            view.tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil ditambahkan!");
            view.bersihkanForm();
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(AlertType.ERROR, "Kesalahan Format", "Harga dan jumlah harus berupa angka yang valid!");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(AlertType.WARNING, "Peringatan Input", ex.getMessage());
        }
    }

    // Menangani klik tombol Hapus Aset Terpilih
    private void tanganiHapusAset() {
        try {
            Aset terpilih = view.getTabelAset().getSelectionModel().getSelectedItem();
            prosesHapusAset(terpilih);
            view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
            view.tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil dihapus.");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(AlertType.WARNING, "Peringatan", ex.getMessage());
        }
    }

    // Memvalidasi input, mengonversi angka, dan membuat objek subclass sesuai kategori
    public void prosesTambahAset(String kode, String nama, String kategori,
                                 String hargaText, String jumlahText,
                                 String kondisi, String keterangan) {
        if (kode == null || kode.trim().isEmpty()
                || nama == null || nama.trim().isEmpty()
                || kategori == null || kategori.trim().isEmpty()
                || hargaText == null || hargaText.trim().isEmpty()
                || jumlahText == null || jumlahText.trim().isEmpty()
                || kondisi == null || kondisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode, nama, kategori, harga, jumlah, dan kondisi wajib diisi!");
        }

        double harga = Double.parseDouble(hargaText.trim());
        int jumlah = Integer.parseInt(jumlahText.trim());
        Aset asetBaru;

        if ("Peralatan Produksi".equalsIgnoreCase(kategori.trim())
                || "Peralatan Pendingin".equalsIgnoreCase(kategori.trim())) {
            asetBaru = new AsetProduksi(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
        } else {
            asetBaru = new AsetOperasional(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
        }

        pengelola.tambahAset(asetBaru);
        observableDaftarAset.add(asetBaru);
    }

    // Menghapus aset terpilih dari Model dan memperbarui tampilan TableView
    public void prosesHapusAset(Aset asetTerpilih) {
        if (asetTerpilih == null) {
            throw new IllegalArgumentException("Pilih data aset pada tabel yang ingin dihapus!");
        }
        pengelola.hapusAset(asetTerpilih);
        observableDaftarAset.remove(asetTerpilih);
    }

    // Mengambil ObservableList untuk sinkronisasi tabel JavaFX
    public ObservableList<Aset> getObservableDaftarAset() {
        return observableDaftarAset;
    }

    // Menghasilkan teks ringkasan total nilai seluruh aset dalam format rupiah
    public String getRingkasanTotalNilai() {
        double total = pengelola.hitungTotalNilaiAset();
        return "Total Nilai Aset: Rp" + String.format("%,.2f", total);
    }
}