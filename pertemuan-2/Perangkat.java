/*
 * ============================================================
 *  PERTEMUAN 2 | Data Type, Variable, Method and Expression
 *  File   : Perangkat.java
 *  Fokus  : Attribute dengan berbagai data type (String, double)
 *  Tanda  : bagian yang diberi komentar [P2] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class Perangkat {
    // [P2] Data type String
    String nama;        // String
    String jenis;
    String merek;
    String kerusakan;
    String status = "Menunggu";
    // [P2] Data type double
    double biaya;       // double

    // [P2] Method
    void tampilInfo() {
        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Jenis perangkat: " + jenis);
        System.out.println("Merek          : " + merek);
        System.out.println("Kerusakan      : " + kerusakan);
        System.out.println("Biaya servis   : Rp" + biaya);
        System.out.println("Status         : " + status);
    }
}
