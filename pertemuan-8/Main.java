/*
 * ============================================================
 *  PERTEMUAN 8 | Inheritance Basic
 *  File   : Main.java
 *  Fokus  : Program utama memakai object subclass Komputer
 *  Tanda  : bagian yang diberi komentar [P8] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Perangkat> daftar = new ArrayList<>();

    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("\n=== SISTEM SERVIS PC/LAPTOP ===");
            System.out.println("1. Tambah Servis");
            System.out.println("2. Lihat Data Servis");
            System.out.println("3. Ubah Status Servis");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tambah();
                    break;
                case 2:
                    tampil();
                    break;
                case 3:
                    ubahStatus();
                    break;
                case 4:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 4);
    }

    // Membaca input teks, kalau kosong diisi "-"
    static String ambilTeks(String label) {
        System.out.print(label);
        String teks = input.nextLine().trim();
        return teks.isEmpty() ? "-" : teks;
    }

    // Menambahkan data servis
    static void tambah() {
        System.out.println("\n=== TAMBAH DATA SERVIS ===");

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("Jenis perangkat (PC/Laptop): ");
        String jenis = input.nextLine();

        boolean isLaptop = jenis.equalsIgnoreCase("Laptop");
        boolean isPC = jenis.equalsIgnoreCase("PC");

        if (!isLaptop && !isPC) {
            System.out.println("Jenis perangkat tidak valid!");
            return;
        }

        // Laptop -> merek laptop, PC -> merek komponen
        if (isLaptop) {
            System.out.print("Merek laptop: ");
        } else {
            System.out.print("Merek komponen: ");
        }
        String merek = input.nextLine();

        System.out.print("Kerusakan: ");
        String rusak = input.nextLine();

        System.out.print("Biaya servis: Rp");
        double biaya = input.nextDouble();
        input.nextLine();

        if (biaya < 0) {
            System.out.println("Biaya tidak boleh negatif!");
            return;
        }

        // Input dari user (kosongkan jika tidak ada)
        String catatan = ambilTeks("Catatan (kosongkan jika tidak ada): ");
        String upgrade = ambilTeks("Rencana upgrade (kosongkan jika tidak ada): ");

        String jenisFix = isLaptop ? "Laptop" : "PC";

        // [P8] Object dari subclass Komputer
        Komputer s = new Komputer(nama, jenisFix, merek, rusak);
        s.setBiaya(biaya);
        // [P8] Method milik Komputer (subclass)
        s.setCatatan(catatan);
        s.setUpgradeInfo(upgrade);
        daftar.add(s);

        System.out.println("Data servis berhasil ditambahkan!");
    }

    // Menampilkan data servis
    static void tampil() {
        System.out.println("\n=== DATA SERVIS ===");

        if (daftar.isEmpty()) {
            System.out.println("Belum ada data servis!");
            return;
        }

        for (int i = 0; i < daftar.size(); i++) {
            System.out.println("\nData ke-" + (i + 1));
            daftar.get(i).tampilInfo();
        }
    }

    // Mengubah status servis
    static void ubahStatus() {
        tampil();

        if (daftar.isEmpty()) {
            return;
        }

        System.out.print("\nNomor data yang ingin diubah: ");
        int n = input.nextInt();
        input.nextLine();

        if (n >= 1 && n <= daftar.size()) {
            System.out.println("1. Menunggu");
            System.out.println("2. Sedang diperbaiki");
            System.out.println("3. Selesai");
            System.out.print("Pilih status: ");

            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                daftar.get(n - 1).setStatus("Menunggu");
            } else if (pilih == 2) {
                daftar.get(n - 1).setStatus("Sedang diperbaiki");
            } else if (pilih == 3) {
                daftar.get(n - 1).setStatus("Selesai");
            } else {
                System.out.println("Pilihan status tidak valid!");
                return;
            }

            System.out.println("Status berhasil diubah!");

        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }
}