package soal1;

class Supervisor extends Employee {
    String shift;

    Supervisor(String nama, double gaji, String shift) {
        super(nama, gaji);
        this.shift = shift;
    }

    void tampilkanShift() {
        System.out.println("Shift: " + shift);
    }
}
