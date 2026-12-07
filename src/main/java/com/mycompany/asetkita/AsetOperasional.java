package com.mycompany.asetkita;


public class AsetOperasional extends Aset {

    private String jenisOperasional;


    public AsetOperasional(String kodeAset, String namaAset, double hargaPerolehan,
                           String kondisi, String jenisOperasional) {
        super(kodeAset, namaAset, hargaPerolehan, kondisi);
        setJenisOperasional(jenisOperasional);
    }


    public String getJenisOperasional() {
        return jenisOperasional;
    }


    public void setJenisOperasional(String jenisOperasional) {
        validasiTeksTidakKosong(jenisOperasional, "Jenis operasional");
        this.jenisOperasional = jenisOperasional.trim();
    }


    @Override
    public String getJenisAset() {
        return "Aset Operasional";
    }


    @Override
    public String getKategoriDetail() {
        return jenisOperasional;
    }


    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis Operasional : " + jenisOperasional);
    }
}