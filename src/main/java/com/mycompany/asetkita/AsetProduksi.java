package com.mycompany.asetkita;

// Subclass dari Aset untuk kelompok peralatan produksi dan peralatan pendingin
public class AsetProduksi extends Aset {

    // Konstruktor yang meneruskan data ke superclass Aset menggunakan super()
    public AsetProduksi(String kodeAset, String namaAset, String kategori,
                        double harga, int jumlah, String kondisi, String keterangan) {
        super(kodeAset, namaAset, kategori, harga, jumlah, kondisi, keterangan);
    }

    // Override identitas kelompok aset secara polimorfik
    @Override
    public String getKelompokAset() {
        return "Kelompok Produksi";
    }
}