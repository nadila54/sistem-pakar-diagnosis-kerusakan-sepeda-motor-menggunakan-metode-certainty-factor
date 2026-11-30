public class Pembayaran {
    private int id_pembayaran;
    private int id_konsultasi;
    private String tanggal;
    private double jumlah;
    private String metode;
    private String status;

    public Pembayaran(int id_pembayaran, int id_konsultasi, String tanggal,
                      double jumlah, String metode, String status) {
        this.id_pembayaran = id_pembayaran;
        this.id_konsultasi = id_konsultasi;
        this.tanggal = tanggal;
        this.jumlah = jumlah;
        this.metode = metode;
        this.status = status;
    }

    public void prosesPembayaran() {
        status = "Lunas";
        System.out.println("Pembayaran Rp" + (long) jumlah + " via " + metode + " berhasil");
    }

    public String cekStatus() {
        return status;
    }
}
