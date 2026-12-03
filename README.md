# PERMIN-perpustakaan-mini
Nama: Azhrul Hidayat 7

Kelas: X-PPLG

Deskripsi APK:
Deskripsi Umum
APK PERMIN adalah aplikasi berbasis console atau terminal yang dirancang untuk membantu pengelolaan data buku serta proses peminjaman dan pengembalian buku di perpustakaan secara efisien. Aplikasi ini dibangun menggunakan bahasa pemograman Java dengan menerapkan konsep Pemrograman Berorientasi Objek (PBO) dan logika pemrograman dasar.  
⚙️ 6 Fitur Utama Aplikasi
1. Tambah Data Buku: Menambahkan buku baru (Judul dan Penulis) dengan status awal yang otomatis diatur menjadi Tersedia tanpa perlu input manual.  
2. Tampilkan Data Buku: Menampilkan daftar seluruh buku yang tersimpan lengkap dengan nomor urut, judul, penulis, dan statusnya.  
3. Ubah Data Buku: Mengubah informasi judul atau penulis buku berdasarkan pencarian nomor/judul (status buku tidak diubah di menu ini demi konsistensi data).  
4. Hapus Data Buku: Menghapus data buku dari daftar dengan validasi keamanan—buku yang sedang berstatus Dipinjam ditolak dan tidak dapat dihapus sebelum dikembalikan.  
5. Peminjaman Buku: Mengubah status buku dari Tersedia menjadi Dipinjam (disertai pesan penolakan jika buku sudah dipinjam orang lain).  
6. Pengembalian Buku: Mengubah status buku kembali dari Dipinjam menjadi Tersedia.  
🛠️ Ketentuan Teknis & Perancangan
Struktur Data: Menggunakan Array atau ArrayList dengan kapasitas penyimpanan minimal 10 buku.  
Validasi & Navigasi: Jika buku yang dicari berdasarkan judul atau nomor tidak ditemukan, sistem akan menampilkan pesan kesalahan dan mengembalikan pengguna ke menu utama.  
Dokumentasi PPL:
Use Case Diagram: Memuat minimal 10 use case yang melibatkan aktor penjaga perpustakaan dan peminjam, lengkap dengan relasi <<include>> dan <<extend>>.  
Mockup UI (Figma): Terdiri dari minimal 5 rancangan layar utama yang konsisten dengan alur fitur pada program (Halaman Utama/Menu, Tambah Data, Ubah Data, Hapus Data, serta Peminjaman & Pengembalian).

Use Case
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-11-27%20090256.png?raw=true)

ui
![alt text](http://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20232810.png?raw=true)
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20232831.png?raw=true)
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20232856.png?raw=true)
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20232916.png?raw=true)
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20232933.png?raw=true)

OUTPUT
![alt text](https://github.com/AsepMangUcok/PERMIN-perpustakaan-mini/blob/main/Screenshot%202026-12-03%20235802.png?raw=true)
