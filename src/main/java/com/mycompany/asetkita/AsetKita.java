package com.mycompany.asetkita;

import java.util.Scanner;

public class AsetKita {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        KelolaAset pengelola = new KelolaAset();
        int pilihan;

        while (true) {
            System.out.println("\n==============================");
            System.out.println("          ASETKITA");
            System.out.println("   SISTEM MANAJEMEN ASET UMKM");
            System.out.println("==============================");
            System.out.println("1. Tambah Data Aset");
            System.out.println("2. Tampilkan Data Aset");
            System.out.println("3. Keluar");
            System.out.println("==============================");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input menu harus berupa angka!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.println("\n=== TAMBAH DATA ASET ===");
                    try {
                        System.out.print("Kode Aset       : ");
                        String kode = input.nextLine();

                        System.out.print("Nama Aset       : ");
                        String nama = input.nextLine();

                        System.out.print("Harga Perolehan : ");
                        double harga = Double.parseDouble(input.nextLine().trim());

                        System.out.print("Kondisi Aset    : ");
                        String kondisi = input.nextLine();

                        System.out.print("Jenis Produksi  : ");
                        String jenis = input.nextLine();

                        // Membuat objek AsetProduksi dan menyimpannya ke pengelola
                        AsetProduksi aset = new AsetProduksi(kode, nama, harga, kondisi, jenis);
                        pengelola.tambahAset(aset);

                        // Menampilkan pesan sukses langsung di lapisan terminal
                        System.out.println("Aset berhasil ditambahkan!");

                    } catch (NumberFormatException e) {
                        System.out.println("Gagal: Harga perolehan harus berupa angka!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Gagal: " + e.getMessage());
                    }
                    break;

                case 2:
                    pengelola.tampilkanAset();
                    break;

                case 3:
                    System.out.println("\nTerima kasih telah menggunakan AsetKita!");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia. Silakan coba lagi.");
            }
        }
    }
}