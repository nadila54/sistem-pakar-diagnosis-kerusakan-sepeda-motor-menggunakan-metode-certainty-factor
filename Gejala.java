public class Gejala {
    private int id_gejala;
    private String kode_gejala;
    private String nama_gejala;
    private String deskripsi;

    public Gejala(int id_gejala, String kode_gejala, String nama_gejala, String deskripsi) {
        this.id_gejala = id_gejala;
        this.kode_gejala = kode_gejala;
        this.nama_gejala = nama_gejala;
        this.deskripsi = deskripsi;
    }

    public int getIdGejala() { return id_gejala; }
    public String getNamaGejala() { return nama_gejala; }

    public void tampilkanGejala() {
        System.out.println("[" + kode_gejala + "] " + nama_gejala + " - " + deskripsi);
    }
}
