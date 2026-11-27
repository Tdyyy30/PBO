// ===== LEVEL 1: CLASS INDUK =====
public class Perangkat {
    protected String nama, jenis, merek, kerusakan, status;
    protected double biaya;

    // Constructor
    public Perangkat(String nama, String jenis, String merek, String kerusakan) {
        this.nama = nama;
        this.jenis = jenis;
        this.merek = merek;
        this.kerusakan = kerusakan;
        this.status = "Menunggu";
        this.biaya = 0;
    }

    // Getter
    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public String getMerek() { return merek; }
    public String getKerusakan() { return kerusakan; }
    public String getStatus() { return status; }
    public double getBiaya() { return biaya; }

    // Setter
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

// ===== LEVEL 2: Komputer mewarisi Perangkat =====
class Komputer extends Perangkat {
    protected String catatan = "-";
    protected String upgradeInfo = "-";

    public Komputer(String nama, String jenis, String merek, String kerusakan) {
        super(nama, jenis, merek, kerusakan);
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public void setUpgradeInfo(String upgradeInfo) {
        this.upgradeInfo = upgradeInfo;
    }

    public String getCatatan() { return catatan; }
    public String getUpgradeInfo() { return upgradeInfo; }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Catatan        : " + catatan);
        System.out.println("Upgrade        : " + upgradeInfo);
    }
}

// ===== LEVEL 3: ServisKomputer mewarisi Komputer =====
// Multilevel: Perangkat -> Komputer -> ServisKomputer
class ServisKomputer extends Komputer {
    private String garansiInfo = "-";

    public ServisKomputer(String nama, String jenis, String merek, String kerusakan) {
        super(nama, jenis, merek, kerusakan);
    }

    public void setGaransiInfo(String garansiInfo) {
        this.garansiInfo = garansiInfo;
    }

    public String getGaransiInfo() { return garansiInfo; }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Garansi        : " + garansiInfo);
    }
}