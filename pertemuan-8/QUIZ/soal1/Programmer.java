package soal1;

class Programmer extends Employee {
    String proyek;

    Programmer(String nama, double gaji, String proyek) {
        super(nama, gaji);
        this.proyek = proyek;
    }

    void tampilkanProyek() {
        System.out.println("Proyek: " + proyek);
    }
}
