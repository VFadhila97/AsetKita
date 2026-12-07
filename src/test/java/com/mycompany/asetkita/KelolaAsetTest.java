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
    void testTambahDanHitungTotalBerbagaiKategoriAset() {
        AsetProduksi aset1 = new AsetProduksi("AST-01", "Mesin Jahit", 3500000.0, "Baik", "Produksi Tekstil");
        AsetOperasional aset2 = new AsetOperasional("AST-02", "Laptop Kasir", 6500000.0, "Baik", "Meja Kasir");

        pengelola.tambahAset(aset1);
        pengelola.tambahAset(aset2);

        assertEquals(2, pengelola.getDaftarAset().size());
        assertEquals(10000000.0, pengelola.hitungTotalNilaiAset(), 0.001);
        assertEquals("Aset Produksi", aset1.getJenisAset());
        assertEquals("Aset Operasional", aset2.getJenisAset());
    }

    @Test
    void testHapusAsetBerhasil() {
        AsetProduksi aset = new AsetProduksi("AST-01", "Mesin Press", 2000000.0, "Baik", "Kemasan");
        pengelola.tambahAset(aset);

        assertTrue(pengelola.hapusAset(aset));
        assertEquals(0, pengelola.getDaftarAset().size());
    }

    @Test
    void testHargaNolAtauNegatifMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AsetProduksi("AST-01", "Mesin Potong", 0.0, "Baik", "Kayu");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new AsetOperasional("AST-02", "Printer", -150000.0, "Baik", "Kantor");
        });
    }

    @Test
    void testKodeAsetDuplikatMelemparException() {
        pengelola.tambahAset(new AsetProduksi("AST-01", "Mesin A", 1000000.0, "Baik", "Pangan"));
        assertThrows(IllegalArgumentException.class, () -> {
            pengelola.tambahAset(new AsetOperasional("ast-01", "Laptop B", 2000000.0, "Baik", "Kantor"));
        });
    }

    @Test
    void testControllerInputTeksBukanAngkaMelemparNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> {
            controller.prosesTambahAset("AST-03", "Mixer", "Aset Produksi", "bukan_angka", "Baik", "Kuliner");
        });
    }
}