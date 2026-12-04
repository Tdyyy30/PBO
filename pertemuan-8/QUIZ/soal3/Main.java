package soal3;

public class Main {
    public static void main(String[] args) {
        StudentDetail s = new StudentDetail("Andi");
        Teacher t = new Teacher("Budi");

        s.tampilkan();
        s.belajar();
        s.kuliah();

        System.out.println();

        t.tampilkan();
        t.mengajar();
    }
}
