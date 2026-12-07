# AsetKita - Sistem Manajemen Aset UMKM

**AsetKita** adalah aplikasi desktop berbasis Java dan JavaFX yang dirancang untuk membantu pelaku Usaha Mikro, Kecil, dan Menengah (UMKM) dalam mencatat, memantau kondisi, mengategorikan aset produksi maupun operasional, serta menghitung total nilai aset secara terstruktur.

## Fitur Utama
- **Tambah Data Aset:** Pencatatan kode aset, nama aset, kategori aset (*Aset Produksi* / *Aset Operasional*), harga perolehan, kondisi fisik, dan spesifikasi dengan validasi input otomatis.
- **Label Spesifikasi Dinamis:** Form input menyesuaikan keterangan secara otomatis antara *Jenis Produksi* dan *Jenis Operasional* sesuai kategori yang dipilih.
- **Daftar Aset Interaktif:** Menampilkan seluruh data aset yang tersimpan ke dalam `TableView`.
- **Hapus Data Aset:** Menghapus data aset terpilih dari daftar.
- **Ringkasan Total Nilai Aset:** Menghitung akumulasi nilai perolehan seluruh aset secara otomatis.

## Arsitektur MVC & Penerapan PBO
Proyek ini menerapkan arsitektur **Model–View–Controller (MVC)** dalam package `com.mycompany.asetkita`:
- **Model (`Aset.java`, `AsetProduksi.java`, `AsetOperasional.java`, `KelolaAset.java`):** Menerapkan *Encapsulation*, *Inheritance*, *Polymorphism* (`@Override`), validasi aturan bisnis dengan `IllegalArgumentException`, dan koleksi `ArrayList<Aset>`.
- **View (`AsetView.java`):** Antarmuka grafis JavaFX murni (`VBox`, `GridPane`, `HBox`, `ComboBox`, `TableView`, dan dialog `Alert`).
- **Controller (`AsetController.java`):** Menangani *event handling*, konversi teks ke numerik, penyesuaian label dinamis, dan penghubung antara `AsetView` dan `KelolaAset`.
- **Entry Point (`AsetKitaGUI.java`, `Launcher.java`, `AsetKita.java`):** Peluncur versi GUI JavaFX maupun versi terminal (CLI).

## Prasyarat Sistem
- Java Development Kit (JDK) 21 atau lebih baru
- Apache Maven 3.8+
- JavaFX (`javafx-controls`)

## Cara Menjalankan Aplikasi
1. Jalankan versi GUI melalui Maven:
   ```bash
   mvn clean javafx:run