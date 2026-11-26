SISTEM MANAJEMEN PRODUK & KASIR TOKO (JAVA CONSOLE)

Proyek Ujian Tengah Semester (UTS) Ganjil Tahun Akademik 2026/2027

Identitas Mahasiswa

- Mata Kuliah: Pemrograman II (CS20-2302)
- Dosen Pengampu: Abd. Charis Fauzan, M.Kom.
- Nama: Ridho Ramadhan
- NIM: [2555201010]
- Program Studi: Ilmu Komputer
- Universitas: Universitas Nahdlatul Ulama Blitar



1. Deskripsi Aplikasi

Sistem Manajemen Produk & Kasir Toko merupakan aplikasi berbasis Java Console yang dirancang untuk membantu proses pengelolaan data produk, pencatatan stok barang, dan transaksi pembelian sederhana.

Aplikasi ini memiliki dua kategori produk, yaitu Makanan dan Elektronik. Setiap kategori memiliki perhitungan harga akhir, diskon, serta ketentuan pajak sesuai dengan jenis produknya.

2. Fitur Utama

1. Lihat Daftar Produk: Menampilkan seluruh produk beserta harga dan jumlah stok.
2. Tambah Produk Baru: Menambahkan produk kategori Makanan atau Elektronik.
3. Transaksi Pembelian: Memasukkan produk ke keranjang belanja dan memperbarui stok secara otomatis.
4. Cetak Struk Pembayaran: Menampilkan rincian transaksi dan total pembayaran.
5. Perhitungan Diskon: Memberikan potongan harga sesuai ketentuan diskon.
6. Perhitungan Pajak: Menghitung PPN sebesar 11% khusus produk elektronik.

3. Class Diagram (UML)

Class diagram menggambarkan hubungan antara class Produk, ProdukMakanan, ProdukElektronik, Diskonable, Transaksi, dan Main dalam aplikasi.

File diagram:
"class-diagram.png"

4. Penerapan Konsep Pemrograman Berorientasi Objek (PBO)

1. Class & Object: Menggunakan enam class utama dalam program.
2. Attribute & Method: Menggunakan atribut dan method untuk mengelola data produk serta transaksi.
3. Encapsulation: Menggunakan modifier private serta getter dan setter.
4. Inheritance: Class ProdukMakanan dan ProdukElektronik mewarisi class Produk.
5. Abstraction: Class Produk menggunakan abstract class dan abstract method.
6. Interface: Interface Diskonable diterapkan pada kedua subclass.
7. Polymorphism: Menggunakan method overriding dan ArrayList<Produk> untuk menampung berbagai jenis objek produk.

5. Struktur File Program

- "Produk.java"
- "ProdukMakanan.java"
- "ProdukElektronik.java"
- "Diskonable.java"
- "Transaksi.java"
- "Main.java"
- "README.md"


6. Teknologi yang Digunakan

- Bahasa Pemrograman: Java
- Konsep Pemrograman: Object-Oriented Programming (OOP)
- Platform: Java Console
- Editor: NetBeans IDE
- Java Development Kit (JDK)

7. Cara Menjalankan Program

1. Pastikan JDK sudah terpasang pada komputer.
2. Buka folder proyek menggunakan NetBeans atau terminal.
3. Pastikan seluruh file Java berada pada struktur package yang sesuai.
4. Kompilasi seluruh file Java apabila menggunakan terminal:

javac *.java

5. Jalankan program utama:

java Main

8. Tujuan Pembuatan Proyek

Proyek ini dibuat sebagai bentuk penerapan materi Pemrograman II, khususnya konsep Pemrograman Berorientasi Objek (PBO) dalam membangun aplikasi sederhana yang dapat digunakan untuk mengelola produk dan transaksi kasir toko.



Penyusun:
Ridho Ramadhan
Program Studi Ilmu Komputer
Universitas Nahdlatul Ulama Blitar
Tahun Akademik 2026/2027
