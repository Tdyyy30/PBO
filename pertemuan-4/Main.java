/*
 * ============================================================
 *  PERTEMUAN 4 | Function and Parameter
 *  File   : Main.java
 *  Fokus  : Memecah program jadi function dengan parameter dan return value
 *  Tanda  : bagian yang diberi komentar [P4] = materi baru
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
            tampilMenu();
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1: tambah(); break;
                case 2: tampil(); break;
                case 3: ubahStatus(); break;
                case 4: System.out.println("Program selesai. Terima kasih!"); break;
                default: System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);
    }

    // [P4] Function tanpa parameter
    static void tampilMenu() {
        System.out.println("\n=== SISTEM SERVIS PC/LAPTOP ===");
        System.out.println("1. Tambah Servis");
        System.out.println("2. Lihat Data Servis");
        System.out.println("3. Ubah Status Servis");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    }

    // [P4] Function dengan parameter + return value
    static boolean jenisValid(String jenis) {
        return jenis.equalsIgnoreCase("PC") || jenis.equalsIgnoreCase("Laptop");
    }

    // [P4] Function dengan parameter
    static void ubahStatusKe(int nomor, String statusBaru) {
        daftar.get(nomor - 1).status = statusBaru;
    }

    // [P4] Function untuk fitur Tambah
    static void tambah() {
        System.out.println("\n=== TAMBAH DATA SERVIS ===");

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();
        System.out.print("Jenis perangkat (PC/Laptop): ");
        String jenis = input.nextLine();

        if (!jenisValid(jenis)) {
            System.out.println("Jenis perangkat tidak valid!");
            return;
        }

        System.out.print("Merek: ");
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

        Perangkat p = new Perangkat(nama, jenis, merek, rusak);
        p.biaya = biaya;
        daftar.add(p);
        System.out.println("Data servis berhasil ditambahkan!");
    }

    // [P4] Function untuk fitur Lihat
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

    // [P4] Function untuk fitur Ubah Status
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
                ubahStatusKe(n, "Menunggu");
            } else if (pilih == 2) {
                ubahStatusKe(n, "Sedang diperbaiki");
            } else if (pilih == 3) {
                ubahStatusKe(n, "Selesai");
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
