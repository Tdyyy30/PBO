class ServisKomputer extends Komputer {
    private String garansiInfo = "-";

    public ServisKomputer(String nama, String jenis, String merek, String kerusakan) {
        super(nama, jenis, merek, kerusakan);
    }

    public void setGaransiInfo(String garansiInfo) {
        this.garansiInfo = garansiInfo;
    }

    public String getGaransiInfo() { return garansiInfo; }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Garansi        : " + garansiInfo);
    }
}