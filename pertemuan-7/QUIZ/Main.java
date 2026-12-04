public class Main {
    private String nim, nama;
    private double Nilaitugas, NilaiUTS, NilaiUAS;

    public Main(String nim, String nama, double NilaiUTS, double NilaiUAS, double Nilaitugas) {
        this.nim = nim;
        this.nama = nama;
        setNilaitugas(Nilaitugas);
        setNilaiUTS(NilaiUTS);
        setNilaiUAS(NilaiUAS);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiUTS() {
        return NilaiUTS;
    }

    public double getNilaiUAS() {
        return NilaiUAS;
    }

    public double getNilaitugas() {
        return Nilaitugas;
    }

    public void setNilaitugas(double n) {
        if (n >= 0 && n <= 100) {
            Nilaitugas = n;
        } else {
            System.out.println("Nilai tugas tidak valid! harus antara 0 dan 100");
        }
    }
}
