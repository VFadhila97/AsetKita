package com.mycompany.asetkita;

import java.io.File;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Pengujian otomatis JUnit 5 untuk memverifikasi CRUD, Controller, dan File I/O CSV
public class KelolaAsetTest {

    private static final String FILE_TEST = "test_data_aset.csv";
    private KelolaAset pengelola;
    private AsetController controller;

    // Menyiapkan file uji bersih sebelum setiap skenario test dijalankan
    @BeforeEach
    void setUp() {
        hapusFileTest();
        pengelola = new KelolaAset(FILE_TEST);
        controller = new AsetController(pengelola);
    }

    // Menghapus file sementara setelah pengujian selesai
    @AfterEach
    void tearDown() {
        hapusFileTest();
    }

    private void hapusFileTest() {
        File file = new File(FILE_TEST);
        if (file.exists()) {
            file.delete();
        }
    }

    // Menguji penambahan aset beda kategori, perhitungan total, dan penyimpanan permanen CSV
    @Test
    void testTambahSimpanPermanenDanMuatUlangFile() {
        AsetProduksi aset1 = new AsetProduksi("AST001", "Mesin Espresso", "Peralatan Produksi", 8500000.0, 1, "Baik", "Kopi");
        AsetOperasional aset2 = new AsetOperasional("AST006", "Laptop", "Perangkat Elektronik dan IT", 6500000.0, 2, "Baik", "Kasir");

        pengelola.tambahAset(aset1);
        pengelola.tambahAset(aset2);

        KelolaAset pengelolaBaru = new KelolaAset(FILE_TEST);

        assertEquals(2, pengelolaBaru.getDaftarAset().size());
        assertEquals(21500000.0, pengelolaBaru.hitungTotalNilaiAset(), 0.001);
        assertEquals("Kelompok Produksi", aset1.getKelompokAset());
        assertEquals("Kelompok Operasional", aset2.getKelompokAset());
    }

    // Menguji pembaruan harga, jumlah, dan kondisi aset serta sinkronisasi ke file CSV
    @Test
    void testUpdateAsetDanSimpanKeFile() {
        controller.prosesTambahAset("AST001", "Mesin Espresso", "Peralatan Produksi", "8500000", "1", "Baik", "Lama");
        controller.prosesUpdateAset("AST001", "Mesin Espresso Pro", "Peralatan Produksi", "9000000", "2", "Rusak Ringan", "Servis");

        KelolaAset pengelolaBaru = new KelolaAset(FILE_TEST);
        Aset hasil = pengelolaBaru.getDaftarAset().get(0);

        assertEquals("Mesin Espresso Pro", hasil.getNamaAset());
        assertEquals(9000000.0, hasil.getHarga(), 0.001);
        assertEquals(2, hasil.getJumlah());
        assertEquals("Rusak Ringan", hasil.getKondisi());
        assertEquals(18000000.0, pengelolaBaru.hitungTotalNilaiAset(), 0.001);
    }

    // Menguji penghapusan aset dan pembaruan isi file CSV
    @Test
    void testHapusAsetBerhasil() {
        AsetProduksi aset = new AsetProduksi("AST003", "Blender", "Peralatan Produksi", 1200000.0, 1, "Baik", "-");
        pengelola.tambahAset(aset);

        assertTrue(pengelola.hapusAset(aset));
        assertEquals(0, new KelolaAset(FILE_TEST).getDaftarAset().size());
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
    
    // Menguji normalisasi otomatis kode aset huruf kecil menjadi huruf kapital
    @Test
    void testNormalisasiKodeAsetHurufKapital() {
        controller.prosesTambahAset("ast007", "Timbangan Digital", "Peralatan Produksi", "350000", "1", "Baik", "-");
        assertEquals("AST007", pengelola.getDaftarAset().get(0).getKodeAset());
    }
}