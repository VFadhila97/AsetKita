package com.mycompany.asetkita;

// Superclass entitas dasar aset UMKM (menerapkan enkapsulasi & validasi data)
public class Aset {

    private static final double HARGA_MINIMUM = 0.0;
    private static final int JUMLAH_MINIMUM = 1;

    private String kodeAset;
    private String namaAset;
    private String kategori;
    private double harga;
    private int jumlah;
    private String kondisi;
    private String keterangan;

    // Konstruktor utama untuk menginisialisasi objek Aset sekaligus memvalidasi input
    public Aset(String kodeAset, String namaAset, String kategori,
                double harga, int jumlah, String kondisi, String keterangan) {
        setKodeAset(kodeAset);
        setNamaAset(namaAset);
        setKategori(kategori);
        setHarga(harga);
        setJumlah(jumlah);
        setKondisi(kondisi);
        setKeterangan(keterangan);
    }

    /// Getter dan Setter Kode Aset (validasi tidak boleh kosong & normalisasi huruf kapital)
    public String getKodeAset() { return kodeAset; }
    public void setKodeAset(String kodeAset) {
        validasiTeksTidakKosong(kodeAset, "Kode aset");
        this.kodeAset = kodeAset.trim().toUpperCase();
    }

    // Getter dan Setter Nama Aset (validasi tidak boleh kosong)
    public String getNamaAset() { return namaAset; }
    public void setNamaAset(String namaAset) {
        validasiTeksTidakKosong(namaAset, "Nama aset");
        this.namaAset = namaAset.trim();
    }

    // Getter dan Setter Kategori Aset (validasi tidak boleh kosong)
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) {
        validasiTeksTidakKosong(kategori, "Kategori aset");
        this.kategori = kategori.trim();
    }

    // Getter dan Setter Harga Satuan (validasi wajib lebih dari Rp0)
    public double getHarga() { return harga; }
    public void setHarga(double harga) {
        if (harga <= HARGA_MINIMUM) {
            throw new IllegalArgumentException("Harga harus lebih dari Rp0.");
        }
        this.harga = harga;
    }

    // Getter dan Setter Jumlah Unit (validasi minimal 1 unit)
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) {
        if (jumlah < JUMLAH_MINIMUM) {
            throw new IllegalArgumentException("Jumlah barang minimal 1 unit.");
        }
        this.jumlah = jumlah;
    }

    // Getter dan Setter Kondisi Fisik Aset
    public String getKondisi() { return kondisi; }
    public void setKondisi(String kondisi) {
        validasiTeksTidakKosong(kondisi, "Kondisi aset");
        this.kondisi = kondisi.trim();
    }

    // Getter dan Setter Keterangan Tambahan (opsional, default "-")
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) {
        this.keterangan = (keterangan == null || keterangan.trim().isEmpty()) ? "-" : keterangan.trim();
    }

    // Menghitung total nilai aset berdasarkan harga dikali jumlah unit
    public double getSubtotalNilai() {
        return harga * jumlah;
    }

    // Method polimorfik untuk identitas kelompok aset (di-override oleh subclass)
    public String getKelompokAset() {
        return "Aset Umum";
    }

    // Menampilkan rincian data aset ke terminal (untuk versi CLI)
    public void tampilkanInfo() {
        System.out.println("Kode Aset  : " + kodeAset);
        System.out.println("Nama Aset  : " + namaAset);
        System.out.println("Kategori   : " + kategori + " (" + getKelompokAset() + ")");
        System.out.println("Harga      : Rp" + String.format("%,.2f", harga) + " x " + jumlah);
        System.out.println("Kondisi    : " + kondisi);
        System.out.println("Keterangan : " + keterangan);
    }

    // Helper validasi untuk menolak input String kosong atau null
    protected void validasiTeksTidakKosong(String nilai, String namaField) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " tidak boleh kosong.");
        }
    }
}