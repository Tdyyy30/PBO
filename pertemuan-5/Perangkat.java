/*
 * ============================================================
 *  PERTEMUAN 5 | Encapsulation (Concept)
 *  File   : Perangkat.java
 *  Fokus  : Encapsulation: attribute private + getter/setter
 *  Tanda  : bagian yang diberi komentar [P5] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class Perangkat {
    // [P5] private: tidak bisa diakses langsung dari luar class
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

    // [P5] Getter: membaca nilai attribute private
    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public String getMerek() { return merek; }
    public String getKerusakan() { return kerusakan; }
    public String getStatus() { return status; }
    public double getBiaya() { return biaya; }

    // [P5] Setter: mengubah nilai attribute private
    public void setStatus(String status) {
        this.status = status;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }

    public void tampilInfo() {
        System.out.println("Nama pelanggan : " + nama);
        System.out.println("Jenis perangkat: " + jenis);
        System.out.println("Merek          : " + merek);
        System.out.println("Kerusakan      : " + kerusakan);
        System.out.println("Biaya servis   : Rp" + biaya);
        System.out.println("Status         : " + status);
    }
}
