// Pertemuan 7: Memory Management (simple variable, reference variable, calling sequence)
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
        Perangkat p = new Perangkat("Tedy", "Laptop", "Asus", "Laptop lambat");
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