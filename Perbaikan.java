public class Perbaikan {
    private int id_perbaikan;
    private int id_konsultasi;
    private int id_mekanik;
    private String tanggal;
    private double biaya;

    public Perbaikan(int id_perbaikan, int id_konsultasi, int id_mekanik,
                     String tanggal, double biaya) {
        this.id_perbaikan = id_perbaikan;
        this.id_konsultasi = id_konsultasi;
        this.id_mekanik = id_mekanik;
        this.tanggal = tanggal;
        this.biaya = biaya;
    }

    public double getBiaya() { return biaya; }

    public void ubahStatusPerbaikan() {
        System.out.println("Status perbaikan " + id_perbaikan + " diperbarui");
    }
}
