package com.mycompany.asetkita;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AsetController {

    private final KelolaAset pengelola;
    private final ObservableList<Aset> observableDaftarAset;

    public AsetController() {
        this.pengelola = new KelolaAset();
        this.observableDaftarAset = FXCollections.observableArrayList();
    }

    public void prosesTambahAset(String kode, String nama, String hargaText,
                                 String kondisi, String jenis) {
        if (kode == null || kode.trim().isEmpty()
                || nama == null || nama.trim().isEmpty()
                || hargaText == null || hargaText.trim().isEmpty()
                || kondisi == null || kondisi.trim().isEmpty()
                || jenis == null || jenis.trim().isEmpty()) {
            throw new IllegalArgumentException("Semua kolom wajib diisi!");
        }

        double harga = Double.parseDouble(hargaText.trim());
        AsetProduksi asetBaru = new AsetProduksi(kode, nama, harga, kondisi, jenis);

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