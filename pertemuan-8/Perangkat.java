// Pertemuan 8: Inheritance Basic - ini class induk (superclass)
// Perubahan: private -> protected supaya bisa diakses subclass
public class Perangkat {
    protected String nama, jenis, merek, kerusakan, status;
    protected double biaya;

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
