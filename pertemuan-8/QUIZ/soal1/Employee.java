package soal1;

class Employee {
    String nama;
    double gaji;

    Employee(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: Rp" + gaji);
    }
}
