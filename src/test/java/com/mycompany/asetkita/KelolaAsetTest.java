package com.mycompany.asetkita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KelolaAsetTest {

    private KelolaAset pengelola;
    private AsetController controller;

    @BeforeEach
    void setUp() {
        pengelola = new KelolaAset();
        controller = new AsetController();
    }

    @Test
    void testTambahDanHitungTotalAsetNormal() {
        // Arrange
        AsetProduksi aset1 = new AsetProduksi("AST-01", "Mesin Jahit", 3500000.0, "Baik", "Tekstil");
        AsetProduksi aset2 = new AsetProduksi("AST-02", "Oven Roti", 5000000.0, "Baik", "Kuliner");

        // Act
        pengelola.tambahAset(aset1);
        pengelola.tambahAset(aset2);

        // Assert
        assertEquals(2, pengelola.getDaftarAset().size());
        assertEquals(8500000.0, pengelola.hitungTotalNilaiAset(), 0.001);
        assertEquals("Tekstil", aset1.getKategoriDetail());
    }

    @Test
    void testHapusAsetBerhasil() {
        // Arrange
        AsetProduksi aset = new AsetProduksi("AST-01", "Mesin Press", 2000000.0, "Baik", "Kemasan");
        pengelola.tambahAset(aset);

        // Act
        boolean terhapus = pengelola.hapusAset(aset);

        // Assert
        assertTrue(terhapus);
        assertEquals(0, pengelola.getDaftarAset().size());
        assertEquals(0.0, pengelola.hitungTotalNilaiAset(), 0.001);
    }

    @Test
    void testHargaNolAtauNegatifMelemparException() {
        // Kasus batas harga = 0 dan harga negatif
        assertThrows(IllegalArgumentException.class, () -> {
            new AsetProduksi("AST-01", "Mesin Potong", 0.0, "Baik", "Kayu");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new AsetProduksi("AST-02", "Mesin Potong", -150000.0, "Baik", "Kayu");
        });
    }

    @Test
    void testKodeAsetDuplikatMelemparException() {
        // Arrange
        pengelola.tambahAset(new AsetProduksi("AST-01", "Mesin A", 1000000.0, "Baik", "Pangan"));

        // Act & Assert (tidak peka huruf besar/kecil)
        assertThrows(IllegalArgumentException.class, () -> {
            pengelola.tambahAset(new AsetProduksi("ast-01", "Mesin B", 2000000.0, "Baik", "Pangan"));
        });
    }

    @Test
    void testControllerInputTeksBukanAngkaMelemparNumberFormatException() {
        // Act & Assert
        assertThrows(NumberFormatException.class, () -> {
            controller.prosesTambahAset("AST-03", "Mixer", "bukan_angka", "Baik", "Kuliner");
        });
    }
}