package soal1;

public class Main {
    public static void main(String[] args) {
        Supervisor s = new Supervisor("Doni", 8500000, "Pagi");
        Programmer p = new Programmer("Rina", 7500000, "Aplikasi Web");

        s.tampilkanData();
        s.tampilkanShift();

        System.out.println();

        p.tampilkanData();
        p.tampilkanProyek();
    }
}
