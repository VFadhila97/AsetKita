package com.mycompany.asetkita;

import java.util.ArrayList;

// Model pengelola koleksi daftar aset menggunakan ArrayList<Aset> (Polimorfisme)
public class KelolaAset {

    private final ArrayList<Aset> daftarAset;

    // Menginisialisasi ArrayList kosong untuk menampung objek Aset
    public KelolaAset() {
        this.daftarAset = new ArrayList<>();
    }

    // Menambahkan aset baru setelah memastikan kode aset belum terdaftar
    public void tambahAset(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("Objek aset tidak boleh null.");
        }
        if (isKodeSudahAda(aset.getKodeAset())) {
            throw new IllegalArgumentException("Kode aset '" + aset.getKodeAset() + "' sudah terdaftar!");
        }
        daftarAset.add(aset);
    }

    // Menghapus objek aset dari ArrayList
    public boolean hapusAset(Aset aset) {
        return daftarAset.remove(aset);
    }

    // Mengambil seluruh daftar aset yang tersimpan
    public ArrayList<Aset> getDaftarAset() {
        return daftarAset;
    }

    // Menjumlahkan nilai seluruh aset (harga x jumlah)
    public double hitungTotalNilaiAset() {
        double total = 0.0;
        for (Aset aset : daftarAset) {
            total += aset.getSubtotalNilai();
        }
        return total;
    }

    // Mengecek duplikasi kode aset tanpa membedakan huruf besar/kecil
    public boolean isKodeSudahAda(String kodeAset) {
        for (Aset aset : daftarAset) {
            if (aset.getKodeAset().equalsIgnoreCase(kodeAset.trim())) {
                return true;
            }
        }
        return false;
    }

    // Menampilkan daftar aset ke konsol (khusus versi terminal/CLI)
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