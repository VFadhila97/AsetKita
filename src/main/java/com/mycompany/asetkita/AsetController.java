package com.mycompany.asetkita;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert.AlertType;

/**
 * Kelas Controller yang menghubungkan AsetView dengan Model KelolaAset.
 */
public class AsetController {

    private final KelolaAset pengelola;
    private final ObservableList<Aset> observableDaftarAset;
    private AsetView view;

    /**
     * Menginisialisasi controller tanpa komponen tampilan (untuk pengujian unit).
     */
    public AsetController() {
        this.pengelola = new KelolaAset();
        this.observableDaftarAset = FXCollections.observableArrayList();
    }

    /**
     * Menginisialisasi controller dan mengikat event handling ke AsetView.
     *
     * @param view objek antarmuka {@link AsetView}
     */
    public AsetController(AsetView view) {
        this();
        this.view = view;
        this.view.getTabelAset().setItems(observableDaftarAset);
        initController();
    }

    private void initController() {
        view.getTombolTambah().setOnAction(e -> tanganiTambahAset());
        view.getTombolReset().setOnAction(e -> view.bersihkanForm());
        view.getTombolHapus().setOnAction(e -> tanganiHapusAset());
        view.getComboKategori().setOnAction(e -> sesuaikanLabelKategori());
    }

    private void sesuaikanLabelKategori() {
        boolean isOperasional = "Aset Operasional".equals(view.getComboKategori().getValue());
        view.getLabelKeterangan().setText(isOperasional ? "Jenis Operasional" : "Jenis Produksi");
        view.getInputKeterangan().setPromptText(
                isOperasional ? "Contoh: Administrasi / Kasir" : "Contoh: Produksi Tekstil"
        );
    }

    private void tanganiTambahAset() {
        try {
            prosesTambahAset(
                view.getInputKode().getText(),
                view.getInputNama().getText(),
                view.getComboKategori().getValue(),
                view.getInputHarga().getText(),
                view.getInputKondisi().getText(),
                view.getInputKeterangan().getText()
            );
            view.getLabelTotalNilai().setText(getRingkasanTotalNilai());
            view.tampilkanAlert(AlertType.INFORMATION, "Informasi Aset", "Data aset berhasil ditambahkan!");
            view.bersihkanForm();
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(AlertType.ERROR, "Kesalahan Format", "Harga perolehan harus berupa angka yang valid!");
        } catch (IllegalArgumentException ex) {
            view.tampilkanAlert(AlertType.WARNING, "Peringatan Input", ex.getMessage());
        }
    }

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


    public void prosesTambahAset(String kode, String nama, String kategori,
                                 String hargaText, String kondisi, String keterangan) {
        if (kode == null || kode.trim().isEmpty()
                || nama == null || nama.trim().isEmpty()
                || kategori == null || kategori.trim().isEmpty()
                || hargaText == null || hargaText.trim().isEmpty()
                || kondisi == null || kondisi.trim().isEmpty()
                || keterangan == null || keterangan.trim().isEmpty()) {
            throw new IllegalArgumentException("Semua kolom wajib diisi!");
        }

        double harga = Double.parseDouble(hargaText.trim());
        Aset asetBaru;

        if ("Aset Operasional".equalsIgnoreCase(kategori.trim())) {
            asetBaru = new AsetOperasional(kode, nama, harga, kondisi, keterangan);
        } else {
            asetBaru = new AsetProduksi(kode, nama, harga, kondisi, keterangan);
        }

        pengelola.tambahAset(asetBaru);
        observableDaftarAset.add(asetBaru);
    }


    public void prosesHapusAset(Aset asetTerpilih) {
        if (asetTerpilih == null) {
            throw new IllegalArgumentException("Pilih data aset pada tabel yang ingin dihapus!");
        }
        pengelola.hapusAset(asetTerpilih);
        observableDaftarAset.remove(asetTerpilih);
    }


    public ObservableList<Aset> getObservableDaftarAset() {
        return observableDaftarAset;
    }


    public String getRingkasanTotalNilai() {
        double total = pengelola.hitungTotalNilaiAset();
        return "Total Nilai Aset: Rp" + String.format("%,.2f", total);
    }
}