/*
 * ============================================================
 *  PERTEMUAN 7 | Memory Management
 *  File   : Perangkat.java
 *  Fokus  : Tidak berubah dari pertemuan 6
 *  Tanda  : bagian yang diberi komentar [P7] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class Perangkat {
    private String nama, jenis, merek, kerusakan, status;
    private double biaya;

    public Perangkat(String nama, String jenis, String merek, String kerusakan) {
        this.nama = nama;
        this.jenis = jenis;
        this.merek = merek;
        this.kerusakan = kerusakan;
        this.status = "Menunggu";
        this.biaya = 0;
    }

    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public String getMerek() { return merek; }
    public String getKerusakan() { return kerusakan; }
    public String getStatus() { return status; }
    public double getBiaya() { return biaya; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }

    public void tampilInfo() {
        // Label merek menyesuaikan jenis perangkat (studi kasus)
        String labelMerek = jenis.equalsIgnoreCase("PC")
                ? "Merek komponen : "
                : "Merek laptop   : ";

        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Jenis perangkat: " + jenis);
        System.out.println(labelMerek + merek);
        System.out.println("Kerusakan      : " + kerusakan);
        System.out.println("Biaya servis   : Rp" + biaya);
        System.out.println("Status         : " + status);
    }
}
