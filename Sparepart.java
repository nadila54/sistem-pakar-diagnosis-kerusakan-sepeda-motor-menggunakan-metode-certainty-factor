public class Sparepart {
    private int id_sparepart;
    private String nama_sparepart;
    private double harga;
    private int stok;

    public Sparepart(int id_sparepart, String nama_sparepart, double harga, int stok) {
        this.id_sparepart = id_sparepart;
        this.nama_sparepart = nama_sparepart;
        this.harga = harga;
        this.stok = stok;
    }

    public void tambahSparepart() {
        System.out.println("Sparepart " + nama_sparepart + " ditambahkan");
    }

    public void ubahSparepart() {
        System.out.println("Sparepart " + nama_sparepart + " diubah");
    }

    public void hapusSparepart() {
        System.out.println("Sparepart " + nama_sparepart + " dihapus");
    }
}
