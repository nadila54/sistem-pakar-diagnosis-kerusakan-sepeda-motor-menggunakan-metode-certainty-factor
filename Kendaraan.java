public class Kendaraan {
    // Atribut
    private int id_kendaraan;
    private String no_polisi;
    private String merk;
    private String tipe;
    private int tahun;

    // Constructor
    public Kendaraan(int id_kendaraan, String no_polisi, String merk, String tipe, int tahun) {
        this.id_kendaraan = id_kendaraan;
        this.no_polisi = no_polisi;
        this.merk = merk;
        this.tipe = tipe;
        this.tahun = tahun;
    }

    public int getIdKendaraan() { return id_kendaraan; }

    // Method untuk menambah data kendaraan
    public void tambahData() {
        System.out.println("Data kendaraan berhasil ditambahkan");
    }

    // Method untuk menampilkan data kendaraan
    public void tampilkanData() {
        System.out.println("ID Kendaraan : " + id_kendaraan);
        System.out.println("No Polisi    : " + no_polisi);
        System.out.println("Merk         : " + merk);
        System.out.println("Tipe         : " + tipe);
        System.out.println("Tahun        : " + tahun);
    }
}
