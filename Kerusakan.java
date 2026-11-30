public class Kerusakan {
    private int id_kerusakan;
    private String kode_kerusakan;
    private String nama_kerusakan;
    private String solusi;

    public Kerusakan(int id_kerusakan, String kode_kerusakan, String nama_kerusakan, String solusi) {
        this.id_kerusakan = id_kerusakan;
        this.kode_kerusakan = kode_kerusakan;
        this.nama_kerusakan = nama_kerusakan;
        this.solusi = solusi;
    }

    public int getIdKerusakan() { return id_kerusakan; }
    public String getNamaKerusakan() { return nama_kerusakan; }

    public void tampilkanKerusakan() {
        System.out.println("[" + kode_kerusakan + "] " + nama_kerusakan);
    }

    public void tampilkanSolusi() {
        System.out.println("Solusi: " + solusi);
    }
}
