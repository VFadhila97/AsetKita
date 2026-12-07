package com.mycompany.asetkita;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Model pengelola koleksi aset dan penyimpanan permanen ke file CSV (File I/O)
public class KelolaAset {

    private static final String FILE_DEFAULT = "data_aset.csv";
    private static final String HEADER_CSV = "KodeAset;NamaAset;Kategori;Harga;Jumlah;Kondisi;Keterangan";
    private static final String PEMISAH = ";";

    private final ArrayList<Aset> daftarAset;
    private final String namaFile;

    // Konstruktor utama yang otomatis memuat data dari data_aset.csv
    public KelolaAset() {
        this(FILE_DEFAULT);
    }

    // Konstruktor dengan nama file khusus (memudahkan isolasi saat pengujian JUnit 5)
    public KelolaAset(String namaFile) {
        this.namaFile = namaFile;
        this.daftarAset = new ArrayList<>();
        muatDariFile();
    }

    // Menambahkan aset baru, memeriksa duplikasi kode, lalu menyimpan ke file CSV
    public void tambahAset(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("Objek aset tidak boleh null.");
        }
        if (isKodeSudahAda(aset.getKodeAset())) {
            throw new IllegalArgumentException("Kode aset '" + aset.getKodeAset() + "' sudah terdaftar!");
        }
        daftarAset.add(aset);
        simpanKeFile();
    }

    // Memperbarui data aset berdasarkan kodeAset lalu menyimpan perubahan ke file CSV
    public void updateAset(Aset asetDiperbarui) {
        if (asetDiperbarui == null) {
            throw new IllegalArgumentException("Data aset pembaruan tidak boleh null.");
        }
        for (int i = 0; i < daftarAset.size(); i++) {
            if (daftarAset.get(i).getKodeAset().equalsIgnoreCase(asetDiperbarui.getKodeAset())) {
                daftarAset.set(i, asetDiperbarui);
                simpanKeFile();
                return;
            }
        }
        throw new IllegalArgumentException("Aset dengan kode '" + asetDiperbarui.getKodeAset() + "' tidak ditemukan.");
    }

    // Menghapus aset dari daftar lalu memperbarui isi file CSV
    public boolean hapusAset(Aset aset) {
        boolean terhapus = daftarAset.remove(aset);
        if (terhapus) {
            simpanKeFile();
        }
        return terhapus;
    }

    // Mengambil seluruh daftar aset yang tersimpan
    public ArrayList<Aset> getDaftarAset() {
        return daftarAset;
    }

    // Menjumlahkan total nilai seluruh aset (harga x jumlah)
    public double hitungTotalNilaiAset() {
        double total = 0.0;
        for (Aset aset : daftarAset) {
            total += aset.getSubtotalNilai();
        }
        return total;
    }

    // Mengecek duplikasi kode aset tanpa membedakan huruf besar/kecil
    public boolean isKodeSudahAda(String kodeAset) {
        if (kodeAset == null) {
            return false;
        }
        for (Aset aset : daftarAset) {
            if (aset.getKodeAset().equalsIgnoreCase(kodeAset.trim())) {
                return true;
            }
        }
        return false;
    }

    // Menulis seluruh data dari ArrayList ke dalam file CSV secara permanen
    private void simpanKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            writer.write(HEADER_CSV);
            writer.newLine();
            for (Aset aset : daftarAset) {
                String baris = String.join(PEMISAH,
                        bersihkanPemisah(aset.getKodeAset()),
                        bersihkanPemisah(aset.getNamaAset()),
                        bersihkanPemisah(aset.getKategori()),
                        String.valueOf(aset.getHarga()),
                        String.valueOf(aset.getJumlah()),
                        bersihkanPemisah(aset.getKondisi()),
                        bersihkanPemisah(aset.getKeterangan())
                );
                writer.write(baris);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Gagal menyimpan data ke file " + namaFile + ": " + e.getMessage());
        }
    }

    // Membaca data dari file CSV saat aplikasi pertama kali dijalankan
    private void muatDariFile() {
        File file = new File(namaFile);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris = reader.readLine(); // Lewati baris header pertama
            while ((baris = reader.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }
                String[] kolom = baris.split(PEMISAH, -1);
                if (kolom.length >= 7) {
                    String kode = kolom[0];
                    String nama = kolom[1];
                    String kategori = kolom[2];
                    double harga = Double.parseDouble(kolom[3]);
                    int jumlah = Integer.parseInt(kolom[4]);
                    String kondisi = kolom[5];
                    String keterangan = kolom[6];

                    Aset aset;
                    if ("Peralatan Produksi".equalsIgnoreCase(kategori.trim())
                            || "Peralatan Pendingin".equalsIgnoreCase(kategori.trim())) {
                        aset = new AsetProduksi(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
                    } else {
                        aset = new AsetOperasional(kode, nama, kategori, harga, jumlah, kondisi, keterangan);
                    }
                    daftarAset.add(aset);
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            throw new RuntimeException("Gagal membaca data dari file " + namaFile + ": " + e.getMessage());
        }
    }

    // Mencegah karakter titik koma merusak struktur kolom CSV
    private String bersihkanPemisah(String teks) {
        return teks == null ? "-" : teks.replace(PEMISAH, ",");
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