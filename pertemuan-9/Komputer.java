/*
 * ============================================================
 *  PERTEMUAN 9 | Inheritance Details (Case Study)
 *  File   : Komputer.java
 *  Fokus  : Level 2: mewarisi Perangkat
 *  Tanda  : bagian yang diberi komentar [P9] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
// [P9] Level 2: sekaligus induk bagi ServisKomputer
public class Komputer extends Perangkat {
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