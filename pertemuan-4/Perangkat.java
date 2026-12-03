/*
 * ============================================================
 *  PERTEMUAN 4 | Function and Parameter
 *  File   : Perangkat.java
 *  Fokus  : Constructor (method dengan parameter)
 *  Tanda  : bagian yang diberi komentar [P4] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class Perangkat {
    String nama, jenis, merek, kerusakan, status;
    double biaya;

    // [P4] Constructor dengan parameter
    public Perangkat(String nama, String jenis, String merek, String kerusakan) {
        this.nama = nama;
        this.jenis = jenis;
        this.merek = merek;
        this.kerusakan = kerusakan;
        this.status = "Menunggu";
        this.biaya = 0;
    }

    void tampilInfo() {
        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Jenis perangkat: " + jenis);
        System.out.println("Merek          : " + merek);
        System.out.println("Kerusakan      : " + kerusakan);
        System.out.println("Biaya servis   : Rp" + biaya);
        System.out.println("Status         : " + status);
    }
}
