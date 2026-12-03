/*
 * ============================================================
 *  PERTEMUAN 2 | Data Type, Variable, Method and Expression
 *  File   : Main.java
 *  Fokus  : Variable, data type (int, double, boolean), dan expression
 *  Tanda  : bagian yang diberi komentar [P2] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM SERVIS PC/LAPTOP ===");

        // [P2] Variable dengan berbagai data type
        int jumlahPerangkat = 1;
        double biayaServis = 50000;
        double biayaTambahan = 25000;
        boolean garansiAktif = false;

        // [P2] Expression (aritmatika dan ternary)
        double total = biayaServis + biayaTambahan;
        double diskon = garansiAktif ? total * 0.1 : 0;
        double totalBayar = total - diskon;

        Perangkat p = new Perangkat();
        p.nama = "Tedy";
        p.jenis = "Laptop";
        p.merek = "Asus";
        p.kerusakan = "Laptop lambat";
        p.biaya = totalBayar;

        System.out.println("\nJumlah perangkat: " + jumlahPerangkat);
        p.tampilInfo();
        System.out.println("\nTotal biaya     : Rp" + total);
        System.out.println("Diskon          : Rp" + diskon);
        System.out.println("Total bayar     : Rp" + totalBayar);
    }
}
