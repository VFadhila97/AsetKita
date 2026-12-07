package com.mycompany.asetkita;


public class AsetProduksi extends Aset {

    private String jenisProduksi;


    public AsetProduksi(String kodeAset, String namaAset, double hargaPerolehan,
                        String kondisi, String jenisProduksi) {
        super(kodeAset, namaAset, hargaPerolehan, kondisi);
        setJenisProduksi(jenisProduksi);
    }


    public String getJenisProduksi() {
        return jenisProduksi;
    }


    public void setJenisProduksi(String jenisProduksi) {
        validasiTeksTidakKosong(jenisProduksi, "Jenis produksi");
        this.jenisProduksi = jenisProduksi.trim();
    }


    @Override
    public String getKategoriDetail() {
        return jenisProduksi;
    }


    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis Produksi : " + jenisProduksi);
    }
    
    @Override
    public String getJenisAset() {
        return "Aset Produksi";
    }
}