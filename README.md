# AsetKita - Sistem Manajemen Aset UMKM

**AsetKita** adalah aplikasi desktop berbasis Java dan JavaFX yang dirancang untuk membantu pelaku Usaha Mikro, Kecil, dan Menengah (UMKM) dalam mencatat, mengelompokkan, memantau kondisi, serta menghitung total nilai aset usaha secara terstruktur.

## Fitur Utama
- **Data Awal Aset UMKM:** Memuat otomatis 6 contoh data awal (`AST001`–`AST006`) yang mewakili seluruh kategori aset usaha.
- **Tambah Data Aset:** Pencatatan kode aset, nama aset, kategori (6 pilihan kategori UMKM), harga satuan, jumlah unit, kondisi fisik (*Baik*, *Rusak Ringan*, *Rusak Berat*), dan keterangan tambahan dengan validasi input otomatis.
- **6 Kategori Aset Terintegrasi:** Mendukung *Peralatan Produksi*, *Furnitur dan Perlengkapan*, *Perangkat Elektronik dan IT*, *Peralatan Pendingin*, *Peralatan Kebersihan*, dan *Kendaraan Operasional*.
- **Daftar Aset Interaktif:** Menampilkan seluruh data aset yang tersimpan ke dalam `TableView`.
- **Hapus Data Aset:** Menghapus baris data aset yang dipilih dari daftar.
- **Ringkasan Total Nilai Aset:** Menghitung akumulasi nilai seluruh aset (`harga × jumlah`) secara otomatis.

## Arsitektur MVC & Penerapan PBO
Proyek ini menerapkan arsitektur **Model–View–Controller (MVC)** dalam package `com.mycompany.asetkita`:
- **Model (`Aset.java`, `AsetProduksi.java`, `AsetOperasional.java`, `KelolaAset.java`):** Menerapkan *Encapsulation*, *Inheritance*, *Polymorphism* (`@Override getKelompokAset()`), validasi aturan bisnis dengan `IllegalArgumentException`, dan koleksi `ArrayList<Aset>`.
- **View (`AsetView.java`):** Antarmuka grafis JavaFX murni (`VBox`, `GridPane`, `HBox`, `ComboBox`, `TableView`, dan dialog `Alert`) tanpa logika bisnis.
- **Controller (`AsetController.java`):** Menangani *event handling*, konversi teks ke numerik (`try-catch NumberFormatException`), pemetaan kategori ke *subclass* terkait, serta penghubung antara `AsetView` dan `KelolaAset`.
- **Entry Point (`AsetKitaGUI.java`, `Launcher.java`, `AsetKita.java`):** Peluncur versi GUI JavaFX maupun versi terminal (CLI).

## Prasyarat Sistem
- Java Development Kit (JDK) 21 atau lebih baru
- Apache Maven 3.8+
- JavaFX (`javafx-controls`)

## Cara Menjalankan Aplikasi
1. Jalankan versi GUI melalui Maven:
   ```bash
   mvn clean javafx:run