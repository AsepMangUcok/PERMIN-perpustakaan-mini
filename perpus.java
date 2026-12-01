import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    String status;

    Buku(String judul, String penulis, String status) {
        this.judul = judul;
        this.penulis = penulis;
        this.status = status;
    }
}

public class perpus {
    static final int KAPASITAS_MAKS = 10;
    static Buku[] daftarBuku = new Buku[KAPASITAS_MAKS];
    static int jumlahBuku = 0;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        daftarBuku[0] = new Buku("Laskar Pelangi", "Andrea Hirata", "Tersedia");
        daftarBuku[1] = new Buku("Bumi", "Tere Liye", "Dipinjam");
        jumlahBuku = 2;

        int pilihan;
        do {
            tampilkanMenuUtama();
            try {
                pilihan = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                pilihan = -1;
            }

            switch (pilihan) {
                case 1 -> tambahDataBuku();
                case 2 -> tampilkanDataBuku();
                case 3 -> ubahDataBuku();
                case 4 -> hapusDataBuku();
                case 5 -> pinjamBuku();
                case 6 -> kembalikanBuku();
                case 0 -> System.out.println("Keluar dari aplikasi. Terima kasih.");
                default -> System.out.println("Pilihan tidak valid. Silakan pilih angka 0-6.");
            }
        } while (pilihan != 0);
    }

    static void tampilkanMenuUtama() {
        System.out.println("\nAPK PERMIN");
        System.out.println("1. Tambah Data Buku");
        System.out.println("2. Lihat Daftar Data Buku");
        System.out.println("3. Ubah Data Buku");
        System.out.println("4. Hapus Data Buku");
        System.out.println("5. Peminjaman Buku");
        System.out.println("6. Pengembalian Buku");
        System.out.println("0. Keluar Aplikasi");
        System.out.print("Pilih menu: ");
    }

    static int cariIndexBuku(String kataKunci) {
        String bersih = kataKunci.trim();
        if (bersih.isEmpty()) {
            return -1;
        }

        try {
            int nomor = Integer.parseInt(bersih);
            int idx = nomor - 1;
            if (idx >= 0 && idx < jumlahBuku) {
                return idx;
            }
            return -1;
        } catch (NumberFormatException e) {
            for (int i = 0; i < jumlahBuku; i++) {
                if (daftarBuku[i].judul.equalsIgnoreCase(bersih)) {
                    return i;
                }
            }
            return -1;
        }
    }

    static void tambahDataBuku() {
        System.out.println("\nTambah Data Buku");
        if (jumlahBuku >= KAPASITAS_MAKS) {
            System.out.println("Kapasitas penyimpanan penuh (maksimal " + KAPASITAS_MAKS + " buku). Kembali ke menu utama.");
            return;
        }

        System.out.print("Masukkan judul buku: ");
        String judul = input.nextLine().trim();
        System.out.print("Masukkan nama penulis: ");
        String penulis = input.nextLine().trim();

        if (judul.isEmpty() || penulis.isEmpty()) {
            System.out.println("Judul dan penulis tidak boleh kosong. Kembali ke menu utama.");
            return;
        }

        daftarBuku[jumlahBuku] = new Buku(judul, penulis, "Tersedia");
        jumlahBuku++;
        System.out.println("Buku berhasil ditambahkan dengan status: Tersedia.");
    }

    static void tampilkanDataBuku() {
        System.out.println("\nDaftar Buku");
        if (jumlahBuku == 0) {
            System.out.println("Belum ada data buku tersimpan.");
            return;
        }

        for (int i = 0; i < jumlahBuku; i++) {
            Buku b = daftarBuku[i];
            System.out.println((i + 1) + ". Judul: " + b.judul + " | Penulis: " + b.penulis + " | Status: " + b.status);
        }
    }

    static void ubahDataBuku() {
        System.out.println("\nUbah Data Buku");
        System.out.print("Masukkan nomor atau judul buku: ");
        String kunci = input.nextLine();
        int idx = cariIndexBuku(kunci);

        if (idx == -1) {
            System.out.println("Kesalahan: Buku tidak ditemukan. Kembali ke menu utama.");
            return;
        }

        System.out.print("Masukkan judul baru: ");
        String judulBaru = input.nextLine().trim();
        System.out.print("Masukkan penulis baru: ");
        String penulisBaru = input.nextLine().trim();

        if (!judulBaru.isEmpty()) {
            daftarBuku[idx].judul = judulBaru;
        }
        if (!penulisBaru.isEmpty()) {
            daftarBuku[idx].penulis = penulisBaru;
        }

        System.out.println("Data buku berhasil diperbarui. Status tetap: " + daftarBuku[idx].status);
    }

    static void hapusDataBuku() {
        System.out.println("\nHapus Data Buku");
        System.out.print("Masukkan nomor atau judul buku: ");
        String kunci = input.nextLine();
        int idx = cariIndexBuku(kunci);

        if (idx == -1) {
            System.out.println("Kesalahan: Buku tidak ditemukan. Kembali ke menu utama.");
            return;
        }

        if (daftarBuku[idx].status.equalsIgnoreCase("Dipinjam")) {
            System.out.println("Peringatan: Buku sedang berstatus Dipinjam dan tidak boleh dihapus sebelum dikembalikan.");
            return;
        }

        for (int i = idx; i < jumlahBuku - 1; i++) {
            daftarBuku[i] = daftarBuku[i + 1];
        }
        daftarBuku[jumlahBuku - 1] = null;
        jumlahBuku--;

        System.out.println("Data buku berhasil dihapus.");
    }

    static void pinjamBuku() {
        System.out.println("\nPeminjaman Buku");
        System.out.print("Masukkan nomor atau judul buku: ");
        String kunci = input.nextLine();
        int idx = cariIndexBuku(kunci);

        if (idx == -1) {
            System.out.println("Kesalahan: Buku tidak ditemukan. Kembali ke menu utama.");
            return;
        }

        if (!daftarBuku[idx].status.equalsIgnoreCase("Tersedia")) {
            System.out.println("Buku tidak dapat dipinjam karena statusnya saat ini: " + daftarBuku[idx].status);
            return;
        }

        daftarBuku[idx].status = "Dipinjam";
        System.out.println("Peminjaman berhasil. Status buku sekarang: Dipinjam.");
    }

    static void kembalikanBuku() {
        System.out.println("\nTempat Pengembalian Buku");
        System.out.print("Masukkan nomor atau judul buku: ");
        String kunci = input.nextLine();
        int idx = cariIndexBuku(kunci);

        if (idx == -1) {
            System.out.println("Kesalahan: Buku tidak ditemukan. Kembali ke menu utama.");
            return;
        }

        if (!daftarBuku[idx].status.equalsIgnoreCase("Dipinjam")) {
            System.out.println("Buku tidak sedang dipinjam (status saat ini: " + daftarBuku[idx].status + ").");
            return;
        }

        daftarBuku[idx].status = "Tersedia";
        System.out.println("Pengembalian berhasil. Status buku sekarang: Tersedia.");
    }
}