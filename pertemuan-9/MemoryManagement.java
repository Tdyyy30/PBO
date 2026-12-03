/*
 * ============================================================
 *  PERTEMUAN 9 | Inheritance Details (Case Study)
 *  File   : MemoryManagement.java
 *  Fokus  : Reference variable memakai ServisKomputer
 *  Tanda  : bagian yang diberi komentar [P9] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class MemoryManagement {

    public static void main(String[] args) {
        System.out.println("=== MEMORY MANAGEMENT ===");

        // Simple Variables
        int biaya = 50000;
        int tambahan = 25000;
        int total = biaya + tambahan;

        System.out.println("\n-- Simple Variables --");
        System.out.println("Total biaya: Rp" + total);

        // Reference Variables
        System.out.println("\n-- Reference Variables --");
        // [P9] Reference variable tipe induk menunjuk object ServisKomputer
        Perangkat p = new ServisKomputer("Tedy", "Laptop", "Asus", "Laptop lambat");
        tampilData(p);

        // Calling Sequence
        System.out.println("\n-- Calling Sequence --");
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