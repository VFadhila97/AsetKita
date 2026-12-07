package com.mycompany.asetkita;

public class Aset {

    private static final double HARGA_MINIMUM = 0.0;

    private String kodeAset;
    private String namaAset;
    private double hargaPerolehan;
    private String kondisi;

    public Aset(String kodeAset, String namaAset, double hargaPerolehan, String kondisi) {
        setKodeAset(kodeAset);
        setNamaAset(namaAset);
        setHargaPerolehan(hargaPerolehan);
        setKondisi(kondisi);
    }


    public String getKodeAset() {
        return kodeAset;
    }


    public void setKodeAset(String kodeAset) {
        validasiTeksTidakKosong(kodeAset, "Kode aset");
        this.kodeAset = kodeAset.trim();
    }


    public String getNamaAset() {
        return namaAset;
    }


    public void setNamaAset(String namaAset) {
        validasiTeksTidakKosong(namaAset, "Nama aset");
        this.namaAset = namaAset.trim();
    }


    public double getHargaPerolehan() {
        return hargaPerolehan;
    }


    public void setHargaPerolehan(double hargaPerolehan) {
        if (hargaPerolehan <= HARGA_MINIMUM) {
            throw new IllegalArgumentException("Harga perolehan harus lebih dari Rp0.");
        }
        this.hargaPerolehan = hargaPerolehan;
    }


    public String getKondisi() {
        return kondisi;
    }


    public void setKondisi(String kondisi) {
        validasiTeksTidakKosong(kondisi, "Kondisi aset");
        this.kondisi = kondisi.trim();
    }


    public String getKategoriDetail() {
        return "Aset Umum";
    }
    
    public String getJenisAset() {
        return "Aset Umum";
    }


    public void tampilkanInfo() {
        System.out.println("Kode Aset : " + kodeAset);
        System.out.println("Nama Aset : " + namaAset);
        System.out.println("Harga     : Rp" + String.format("%,.2f", hargaPerolehan));
        System.out.println("Kondisi   : " + kondisi);
    }

 
    protected void validasiTeksTidakKosong(String nilai, String namaField) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " tidak boleh kosong.");
        }
    }
}