public class DetailKonsultasi {
    private int id_detail;
    private int id_konsultasi;
    private int id_gejala;
    private double cf_user;

    public DetailKonsultasi(int id_detail, int id_konsultasi, int id_gejala, double cf_user) {
        this.id_detail = id_detail;
        this.id_konsultasi = id_konsultasi;
        this.id_gejala = id_gejala;
        this.cf_user = cf_user;
    }

    public int getIdGejala() { return id_gejala; }
    public double getCfUser() { return cf_user; }

    public void simpanDetail() {
        System.out.println("Detail konsultasi " + id_detail + " tersimpan");
    }
}
