package com.mycompany.asetkita;

import java.util.ArrayList;


public class KelolaAset {

    private final ArrayList<Aset> daftarAset;

    /**
     * Menginisialisasi wadah penyimpanan daftar aset kosong.
     */
    public KelolaAset() {
        this.daftarAset = new ArrayList<>();
    }


    public void tambahAset(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("Objek aset tidak boleh null.");
        }
        if (isKodeSudahAda(aset.getKodeAset())) {
            throw new IllegalArgumentException(
                "Kode aset '" + aset.getKodeAset() + "' sudah terdaftar!"
            );
        }
        daftarAset.add(aset);
    }


    public boolean hapusAset(Aset aset) {
        return daftarAset.remove(aset);
    }


    public ArrayList<Aset> getDaftarAset() {
        return daftarAset;
    }

    public double hitungTotalNilaiAset() {
        double total = 0.0;
        for (Aset aset : daftarAset) {
            total += aset.getHargaPerolehan();
        }
        return total;
    }

    public boolean isKodeSudahAda(String kodeAset) {
        for (Aset aset : daftarAset) {
            if (aset.getKodeAset().equalsIgnoreCase(kodeAset.trim())) {
                return true;
            }
        }
        return false;
    }

    public void tampilkanAset() {
        if (daftarAset.isEmpty()) {
            System.out.println("Belum ada data aset.");
            return;
        }
        System.out.println("\n===== DAFTAR ASET =====");
        for (Aset aset : daftarAset) {
            System.out.println("----------------------");
            aset.tampilkanInfo();
        }
    }
}