public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM SERVIS PC/LAPTOP ===");

        // Membuat object dari class Perangkat
        Perangkat p1 = new Perangkat();
        p1.nama = "Tedy";
        p1.jenis = "Laptop";
        p1.merek = "Asus";
        p1.kerusakan = "Laptop lambat";

        Perangkat p2 = new Perangkat();
        p2.nama = "Budi";
        p2.jenis = "PC";
        p2.merek = "Intel";
        p2.kerusakan = "Tidak bisa menyala";

        System.out.println("\nData ke-1");
        p1.tampilInfo();
        System.out.println("\nData ke-2");
        p2.tampilInfo();
    }
}
