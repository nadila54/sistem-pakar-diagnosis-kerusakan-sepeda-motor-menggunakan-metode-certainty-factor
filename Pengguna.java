import java.time.LocalDate;

public class Pengguna {
    private int id_pengguna;
    private String nama;
    private String no_hp;
    private String alamat;

    public Pengguna(int id_pengguna, String nama, String no_hp, String alamat) {
        this.id_pengguna = id_pengguna;
        this.nama = nama;
        this.no_hp = no_hp;
        this.alamat = alamat;
    }

    public int getIdPengguna() { return id_pengguna; }
    public String getNama() { return nama; }

    public void daftar() {
        System.out.println("Pengguna berhasil mendaftar: " + nama);
    }

    public void buatPesanan() {
        System.out.println("Membuat pesanan servis pada " + LocalDate.now());
    }

    public void lihatRiwayat() {
        System.out.println("Menampilkan riwayat konsultasi " + nama);
    }
}
