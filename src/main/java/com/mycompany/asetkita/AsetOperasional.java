package com.mycompany.asetkita;

// Subclass dari Aset untuk kelompok furnitur, elektronik/IT, kebersihan, dan kendaraan
public class AsetOperasional extends Aset {

    // Konstruktor yang meneruskan data ke superclass Aset menggunakan super()
    public AsetOperasional(String kodeAset, String namaAset, String kategori,
                           double harga, int jumlah, String kondisi, String keterangan) {
        super(kodeAset, namaAset, kategori, harga, jumlah, kondisi, keterangan);
    }

    // Override identitas kelompok aset secara polimorfik
    @Override
    public String getKelompokAset() {
        return "Kelompok Operasional";
    }
}