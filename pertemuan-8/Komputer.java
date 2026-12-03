/*
 * ============================================================
 *  PERTEMUAN 8 | Inheritance Basic
 *  File   : Komputer.java
 *  Fokus  : Subclass level 2: extends, super(), @Override
 *  Tanda  : bagian yang diberi komentar [P8] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
// [P8] extends: Komputer mewarisi semua isi Perangkat
public class Komputer extends Perangkat {
    // [P8] Attribute tambahan khusus Komputer
    protected String catatan = "-";
    protected String upgradeInfo = "-";

    public Komputer(String nama, String jenis, String merek, String kerusakan) {
        // [P8] super(): memanggil constructor class induk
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

    // [P8] Overriding: menimpa method tampilInfo milik induk
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Catatan        : " + catatan);
        System.out.println("Upgrade        : " + upgradeInfo);
    }
}