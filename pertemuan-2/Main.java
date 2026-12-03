public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM SERVIS PC/LAPTOP ===");

        // Variable dengan berbagai tipe data
        int jumlahPerangkat = 1;
        double biayaServis = 50000;
        double biayaTambahan = 25000;
        boolean garansiAktif = false;

        // Expression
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
