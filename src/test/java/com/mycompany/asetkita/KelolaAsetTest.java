package com.mycompany.asetkita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Pengujian otomatis JUnit 5 untuk memverifikasi logika Model dan Controller
public class KelolaAsetTest {

    private KelolaAset pengelola;
    private AsetController controller;

    // Menyiapkan objek baru sebelum setiap skenario test dijalankan
    @BeforeEach
    void setUp() {
        pengelola = new KelolaAset();
        controller = new AsetController();
    }

    // Menguji penambahan aset beda kategori dan perhitungan total nilai (harga x jumlah)
    @Test
    void testTambahDanHitungTotalBerbagaiKategoriUmkm() {
        AsetProduksi aset1 = new AsetProduksi("AST001", "Mesin Espresso", "Peralatan Produksi", 8500000.0, 1, "Baik", "Kopi");
        AsetOperasional aset2 = new AsetOperasional("AST006", "Laptop", "Perangkat Elektronik dan IT", 6500000.0, 2, "Baik", "Kasir");

        pengelola.tambahAset(aset1);
        pengelola.tambahAset(aset2);

        assertEquals(2, pengelola.getDaftarAset().size());
        assertEquals(21500000.0, pengelola.hitungTotalNilaiAset(), 0.001);
        assertEquals("Kelompok Produksi", aset1.getKelompokAset());
        assertEquals("Kelompok Operasional", aset2.getKelompokAset());
    }

    // Menguji penghapusan aset dari daftar
    @Test
    void testHapusAsetBerhasil() {
        AsetProduksi aset = new AsetProduksi("AST003", "Blender", "Peralatan Produksi", 1200000.0, 1, "Baik", "-");
        pengelola.tambahAset(aset);

        assertTrue(pengelola.hapusAset(aset));
        assertEquals(0, pengelola.getDaftarAset().size());
    }

    // Menguji penolakan harga <= 0 dan jumlah < 1 dengan IllegalArgumentException
    @Test
    void testHargaAtauJumlahTidakValidMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AsetProduksi("AST001", "Blender", "Peralatan Produksi", 0.0, 1, "Baik", "-");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new AsetOperasional("AST006", "Laptop", "Perangkat Elektronik dan IT", 5000000.0, 0, "Baik", "-");
        });
    }

    // Menguji penolakan kode aset duplikat (case-insensitive)
    @Test
    void testKodeAsetDuplikatMelemparException() {
        pengelola.tambahAset(new AsetProduksi("AST001", "Mesin Espresso", "Peralatan Produksi", 8500000.0, 1, "Baik", "-"));
        assertThrows(IllegalArgumentException.class, () -> {
            pengelola.tambahAset(new AsetOperasional("ast001", "Meja Kasir", "Furnitur dan Perlengkapan", 1500000.0, 1, "Baik", "-"));
        });
    }

    // Menguji penanganan input teks bukan angka dengan NumberFormatException
    @Test
    void testControllerInputTeksBukanAngkaMelemparNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> {
            controller.prosesTambahAset("AST007", "Printer Struk", "Perangkat Elektronik dan IT", "bukan_angka", "1", "Baik", "-");
        });
    }
}