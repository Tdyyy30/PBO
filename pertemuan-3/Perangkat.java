// Pertemuan 3: Perangkat tidak berubah, perubahan ada di Main (control statement)
public class Perangkat {
    String nama;        // String
    String jenis;
    String merek;
    String kerusakan;
    String status = "Menunggu";
    double biaya;       // double

    void tampilInfo() {
        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Jenis perangkat: " + jenis);
        System.out.println("Merek          : " + merek);
        System.out.println("Kerusakan      : " + kerusakan);
        System.out.println("Biaya servis   : Rp" + biaya);
        System.out.println("Status         : " + status);
    }
}
