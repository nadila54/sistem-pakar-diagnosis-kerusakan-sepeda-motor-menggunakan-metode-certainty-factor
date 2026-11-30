public class BasisPengetahuan {
    private int id_pengetahuan;
    private int id_gejala;
    private int id_kerusakan;
    private double cf_pakar;

    public BasisPengetahuan(int id_pengetahuan, int id_gejala, int id_kerusakan, double cf_pakar) {
        this.id_pengetahuan = id_pengetahuan;
        this.id_gejala = id_gejala;
        this.id_kerusakan = id_kerusakan;
        this.cf_pakar = cf_pakar;
    }

    public int getIdGejala() { return id_gejala; }
    public int getIdKerusakan() { return id_kerusakan; }
    public double getCfPakar() { return cf_pakar; }

    // CF(H,E) = CF(user) x CF(pakar)
    public double hitungCF(double cf_user) {
        return cf_user * cf_pakar;
    }
}
