import java.util.Scanner;

public class prisma {

    static double luasAlas(double alas, double tinggiSegitiga) {
        return 0.5 * alas * tinggiSegitiga;
    }

    static double volumePrisma(double luasAlas, double tinggiPrisma) {
        return luasAlas * tinggiPrisma;
    }

    static void tampilkanHasil(double luas, double volume) {
        System.out.println("---------------------------");
        System.out.println("           HASIL           ");
        System.out.println("---------------------------");
        System.out.println("LUAS ALAS SEGITIGA : " + luas);
        System.out.println("VOLUME PRISMA      : " + volume);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Alas Segitiga : ");
        double alas = input.nextDouble();

        System.out.print("Masukkan Tinggi Segitiga : ");
        double tinggiSegitiga = input.nextDouble();

        System.out.print("Masukkan Tinggi Prisma : ");
        double tinggiPrisma = input.nextDouble();

        double luas = luasAlas(alas, tinggiSegitiga);
        double volume = volumePrisma(luas, tinggiPrisma);

        tampilkanHasil(luas, volume);
        input.close();
    }
}
