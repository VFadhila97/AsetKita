package com.mycompany.asetkita;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert.AlertType;

// Lapisan Controller (MVC): menghubungkan aksi pengguna di View dengan Model KelolaAset
public class AsetController {

    private final KelolaAset pengelola;
    private final ObservableList<Aset> observableDaftarAset;
    private AsetView view;

    // Konstruktor default yang menggunakan penyimpanan file data_aset.csv
    public AsetController() {
        this(new KelolaAset());
    }

    // Konstruktor dengan objek KelolaAset khusus (digunakan oleh JUnit 5)
    public AsetController(KelolaAset pengelola) {
        this.pengelola = pengelola;
        this.observableDaftarAset = FXCollections.observableArrayList(pengelola.getDaftarAset());
    }

    // Konstruktor utama yang menghubungkan View, memuat data file/awal, dan mengaktifkan tombol
    public AsetController(AsetView view) {
        this();
        this.view = view;
        this.view.getTabelAset().setItems(observableDaftarAset);
        if (observableDaftarAset.isEmpty()) {
            muatDataAwalUmkm();
        }
        this.view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
        initController();
    }

    // Mengisi contoh data awal jika file data_aset.csv belum ada atau masih kosong
    private void muatDataAwalUmkm() {
        prosesTambahAset("AST001", "Mesin Espresso", "Peralatan Produksi", "8500000", "1", "Baik", "Mesin kopi utama");
        prosesTambahAset("AST002", "Meja Kasir", "Furnitur dan Perlengkapan", "1500000", "1", "Baik", "Area kasir depan");
        prosesTambahAset("AST003", "Laptop", "Perangkat Elektronik dan IT", "6500000", "1", "Baik", "Administrasi & POS");
        prosesTambahAset("AST004", "Kulkas", "Peralatan Pendingin", "3200000", "1", "Baik", "Penyimpanan bahan");
        prosesTambahAset("AST005", "Vacuum Cleaner", "Peralatan Kebersihan", "950000", "1", "Baik", "Kebersihan harian");
        prosesTambahAset("AST006", "Sepeda Motor Operasional", "Kendaraan Operasional", "14000000", "1", "Baik", "Pengiriman pesanan");
    }

    // Mendaftarkan event handling tombol dan seleksi baris tabel di View
    private void initController() {
        view.getTombolTambah().setOnAction(e -> tanganiTambahAset());
        view.getTombolUpdate().setOnAction(e -> tanganiUpdateAset());
        view.getTombolReset().setOnAction(e -> view.bersihkanForm());
        view.getTombolHapus().setOnAction(e -> tanganiHapusAset());

        view.getTabelAset().getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru != null) {
                view.isiFormDariAset(baru);
            }
        });
    }

    // Menangani klik tombol Tambah Aset beserta try-catch error handling
    private void tanganiTambahAset() {
        if (view.getInputKode().isDisable()) {
            view.tampilkanAlert(AlertType.WARNING, "Mode Edit Aktif",
                    "Klik 'Update Aset' untuk menyimpan perubahan, atau 'Reset Form' untuk menambah aset baru.");
            return;
        }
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

    // Menangani klik tombol Update Aset untuk menyimpan perubahan harga, jumlah, kondisi, dll.
    private void tanganiUpdateAset() {
        Aset terpilih = view.getTabelAset().getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            view.tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih data aset pada tabel yang ingin diedit terlebih dahulu!");
            return;
        }
        try {
            prosesUpdateAset(
                terpilih.getKodeAset(),
                view.getInputNama().getText(),
                view.getComboKategori().getValue(),
                view.getInputHarga().getText(),
                view.getInputJumlah().getText(),
                view.getComboKondisi().getValue(),
                view.getInputKeterangan().getText()
            );
            view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
            view.tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil diperbarui!");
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
            view.bersihkanForm();
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(AlertType.WARNING, "Peringatan", ex.getMessage());
        }
    }

    // Helper untuk membuat objek AsetProduksi atau AsetOperasional berdasarkan kategori
    private Aset buatObjekAset(String kode, String nama, String kategori,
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

        if ("Peralatan Produksi".equalsIgnoreCase(kategori.trim())
                || "Peralatan Pendingin".equalsIgnoreCase(kategori.trim())) {
            return new AsetProduksi(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
        }
        return new AsetOperasional(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
    }

    // Memvalidasi input, mengonversi angka, dan menambahkan aset baru ke Model & tabel
    public void prosesTambahAset(String kode, String nama, String kategori,
                                 String hargaText, String jumlahText,
                                 String kondisi, String keterangan) {
        Aset asetBaru = buatObjekAset(kode, nama, kategori, hargaText, jumlahText, kondisi, keterangan);
        pengelola.tambahAset(asetBaru);
        observableDaftarAset.add(asetBaru);
    }

    // Memperbarui data aset yang sudah ada pada Model, file CSV, dan tabel GUI
    public void prosesUpdateAset(String kode, String nama, String kategori,
                                 String hargaText, String jumlahText,
                                 String kondisi, String keterangan) {
        Aset asetDiperbarui = buatObjekAset(kode, nama, kategori, hargaText, jumlahText, kondisi, keterangan);
        pengelola.updateAset(asetDiperbarui);

        for (int i = 0; i < observableDaftarAset.size(); i++) {
            if (observableDaftarAset.get(i).getKodeAset().equalsIgnoreCase(kode.trim())) {
                observableDaftarAset.set(i, asetDiperbarui);
                break;
            }
        }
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