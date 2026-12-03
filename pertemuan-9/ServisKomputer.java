/*
 * ============================================================
 *  PERTEMUAN 9 | Inheritance Details (Case Study)
 *  File   : ServisKomputer.java
 *  Fokus  : Level 3: mewarisi Komputer, menambah info garansi
 *  Tanda  : bagian yang diberi komentar [P9] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
// [P9] Level 3: multilevel inheritance (Perangkat -> Komputer -> ServisKomputer)
class ServisKomputer extends Komputer {
    // [P9] Attribute tambahan khusus ServisKomputer
    private String garansiInfo = "-";

    public ServisKomputer(String nama, String jenis, String merek, String kerusakan) {
        super(nama, jenis, merek, kerusakan);
    }

    public void setGaransiInfo(String garansiInfo) {
        this.garansiInfo = garansiInfo;
    }

    public String getGaransiInfo() { return garansiInfo; }

    // [P9] Overriding: super.tampilInfo() menampilkan dua level di atasnya dulu
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Garansi        : " + garansiInfo);
    }
}