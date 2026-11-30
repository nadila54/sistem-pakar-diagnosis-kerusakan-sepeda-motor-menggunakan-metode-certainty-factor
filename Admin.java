public class Admin {
    // Atribut
    private int id_admin;
    private String nama;
    private String username;
    private String password;

    // Constructor
    public Admin(int id_admin, String nama, String username, String password) {
        this.id_admin = id_admin;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    // Method untuk login admin
    public void login() {
        System.out.println("Admin berhasil login");
    }

    // Method untuk mengelola data
    public void kelolaData() {
        System.out.println("Admin mengelola data sistem");
    }

    // Method untuk mencetak laporan
    public void cetakLaporan() {
        System.out.println("Laporan berhasil dicetak");
    }
}
