/*
 * ============================================================
 *  PERTEMUAN 8 | Inheritance Basic
 *  File   : DemoInheritance.java
 *  Fokus  : Bukti pewarisan lewat getSuperclass()
 *  Tanda  : bagian yang diberi komentar [P8] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class DemoInheritance {

    public static void main(String[] args) {
        System.out.println("=== DEMO INHERITANCE ===");

        System.out.println("\nRantai pewarisan:");
        System.out.println("Perangkat -> Komputer");

        // [P8] Object subclass
        Komputer k = new Komputer("Tedy", "Laptop", "Lenovo", "Overheat");
        // [P8] Method diwarisi dari Perangkat
        k.setBiaya(150000);                       // diwarisi dari Perangkat
        // [P8] Method milik Komputer
        k.setCatatan("Cek baterai dan charger");  // milik Komputer
        k.setUpgradeInfo("Tambah RAM, ganti SSD");

        System.out.println("\nKelas objek : " + k.getClass().getSimpleName());
        System.out.println("Induk       : " + k.getClass().getSuperclass().getSimpleName());

        System.out.println("\n-- Data (tampilInfo dari dua level) --");
        k.tampilInfo();
    }
}
