/*
 * ============================================================
 *  PERTEMUAN 7 | Memory Management
 *  File   : MemoryManagement.java
 *  Fokus  : Simple variable, reference variable, calling sequence
 *  Tanda  : bagian yang diberi komentar [P7] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class MemoryManagement {

    public static void main(String[] args) {
        System.out.println("=== MEMORY MANAGEMENT ===");

        // [P7] Simple variable: nilai disimpan langsung di stack
        int biaya = 50000;
        int tambahan = 25000;
        int total = biaya + tambahan;

        System.out.println("\n-- Simple Variables --");
        System.out.println("Total biaya: Rp" + total);

        // Reference Variables
        System.out.println("\n-- Reference Variables --");
        // [P7] Reference variable: menyimpan alamat object di heap
        Perangkat p = new Perangkat("Tedy", "Laptop", "Asus", "Laptop lambat");
        tampilData(p);

        // Calling Sequence
        System.out.println("\n-- Calling Sequence --");
        // [P7] Calling sequence: methodA -> methodB
        methodA();
    }

    static void tampilData(Perangkat p) {
        System.out.println("Nama pelanggan: " + p.getNama());
        System.out.println("Merek perangkat: " + p.getMerek());
    }

    static void methodA() {
        System.out.println("Method A dipanggil");
        methodB();
    }

    static void methodB() {
        System.out.println("Method B dipanggil");
    }
}