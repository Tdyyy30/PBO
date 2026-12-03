public class DemoInheritance {

    public static void main(String[] args) {
        System.out.println("=== DEMO INHERITANCE ===");

        System.out.println("\nRantai pewarisan:");
        System.out.println("Perangkat -> Komputer");

        Komputer k = new Komputer("Tedy", "Laptop", "Lenovo", "Overheat");
        k.setBiaya(150000);                       // diwarisi dari Perangkat
        k.setCatatan("Cek baterai dan charger");  // milik Komputer
        k.setUpgradeInfo("Tambah RAM, ganti SSD");

        System.out.println("\nKelas objek : " + k.getClass().getSimpleName());
        System.out.println("Induk       : " + k.getClass().getSuperclass().getSimpleName());

        System.out.println("\n-- Data (tampilInfo dari dua level) --");
        k.tampilInfo();
    }
}
