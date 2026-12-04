public class daftarbuku {
    String judul;
    String penulis;
    int tahunTerbit;

    public daftarbuku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkaninfobuku() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        daftarbuku buku1 = new daftarbuku("Laskar Pelangi", "Andrea Hirata", 2005);
        daftarbuku buku2 = new daftarbuku("Bumi Manusia", "Pramoedya Ananta Toer", 1980);

        System.out.println("===== DAFTAR BUKU =====");
        buku1.tampilkaninfobuku();
        System.out.println("===== DAFTAR BUKU =====");
        buku2.tampilkaninfobuku();
    }
}
