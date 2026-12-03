/*
 * ============================================================
 *  PERTEMUAN 3 | Control Statement
 *  File   : Main.java
 *  Fokus  : Control statement: do-while, switch, if-else, for
 *  Tanda  : bagian yang diberi komentar [P3] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // [P3] Scanner untuk input, ArrayList untuk menyimpan data
        Scanner input = new Scanner(System.in);
        ArrayList<Perangkat> daftar = new ArrayList<>();
        int pilih;

        // [P3] Perulangan do-while (menu berulang sampai Keluar)
        do {
            System.out.println("\n=== SISTEM SERVIS PC/LAPTOP ===");
            System.out.println("1. Tambah Servis");
            System.out.println("2. Lihat Data Servis");
            System.out.println("3. Ubah Status Servis");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            // [P3] Percabangan switch-case
            switch (pilih) {
                case 1:
                    Perangkat p = new Perangkat();
                    System.out.print("Nama pelanggan: ");
                    p.nama = input.nextLine();
                    System.out.print("Jenis perangkat (PC/Laptop): ");
                    p.jenis = input.nextLine();

                    // [P3] Percabangan if (validasi jenis perangkat)
                    if (!p.jenis.equalsIgnoreCase("PC") && !p.jenis.equalsIgnoreCase("Laptop")) {
                        System.out.println("Jenis perangkat tidak valid!");
                        break;
                    }

                    System.out.print("Merek: ");
                    p.merek = input.nextLine();
                    System.out.print("Kerusakan: ");
                    p.kerusakan = input.nextLine();
                    System.out.print("Biaya servis: Rp");
                    p.biaya = input.nextDouble();
                    input.nextLine();

                    if (p.biaya < 0) {
                        System.out.println("Biaya tidak boleh negatif!");
                        break;
                    }

                    daftar.add(p);
                    System.out.println("Data servis berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.println("\n=== DATA SERVIS ===");
                    if (daftar.isEmpty()) {
                        System.out.println("Belum ada data servis!");
                    } else {
                        // [P3] Perulangan for
                        for (int i = 0; i < daftar.size(); i++) {
                            System.out.println("\nData ke-" + (i + 1));
                            daftar.get(i).tampilInfo();
                        }
                    }
                    break;

                case 3:
                    if (daftar.isEmpty()) {
                        System.out.println("Belum ada data servis!");
                        break;
                    }
                    System.out.print("Nomor data yang ingin diubah: ");
                    int n = input.nextInt();
                    input.nextLine();

                    if (n >= 1 && n <= daftar.size()) {
                        System.out.println("1. Menunggu");
                        System.out.println("2. Sedang diperbaiki");
                        System.out.println("3. Selesai");
                        System.out.print("Pilih status: ");
                        int s = input.nextInt();
                        input.nextLine();

                        // [P3] Percabangan if - else if - else
                        if (s == 1) {
                            daftar.get(n - 1).status = "Menunggu";
                        } else if (s == 2) {
                            daftar.get(n - 1).status = "Sedang diperbaiki";
                        } else if (s == 3) {
                            daftar.get(n - 1).status = "Selesai";
                        } else {
                            System.out.println("Pilihan status tidak valid!");
                            break;
                        }
                        System.out.println("Status berhasil diubah!");
                    } else {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;

                case 4:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);
    }
}
