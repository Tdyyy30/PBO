/*
 * ============================================================
 *  PERTEMUAN 9 | Inheritance Details (Case Study)
 *  File   : DemoInheritance.java
 *  Fokus  : Bukti multilevel inheritance lewat getSuperclass()
 *  Tanda  : bagian yang diberi komentar [P9] = materi baru
 *           di pertemuan ini
 * ============================================================
 */
public class DemoInheritance {

    public static void main(String[] args) {
        System.out.println("=== DEMO MULTILEVEL INHERITANCE ===");

        System.out.println("\nRantai pewarisan:");
        System.out.println("Perangkat -> Komputer -> ServisKomputer");

        // [P9] Object subclass level 3
        ServisKomputer s = new ServisKomputer("Tedy", "Laptop", "Lenovo", "Overheat");
        s.setBiaya(150000);
        s.setCatatan("Cek baterai dan charger");
        s.setUpgradeInfo("Tambah RAM, ganti SSD");
        s.setGaransiInfo("Garansi resmi Lenovo masih aktif");

        // Bukti rantai pewarisan lewat getSuperclass()
        System.out.println("\nKelas objek     : " + s.getClass().getSimpleName());
        System.out.println("Induk level 2   : " + s.getClass().getSuperclass().getSimpleName());
        System.out.println("Induk level 1   : " + s.getClass().getSuperclass().getSuperclass().getSimpleName());

        System.out.println("\n-- Data (tampilInfo dari tiga level) --");
        s.tampilInfo();
    }
}