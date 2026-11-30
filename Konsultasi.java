import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Konsultasi {
    private int id_konsultasi;
    private Date tanggal;
    private int id_pengguna;
    private int id_kendaraan;
    private String hasil_diagnosis;
    private double nilai_cf;

    public Konsultasi(int id_konsultasi, Date tanggal, int id_pengguna,
                      int id_kendaraan, String hasil_diagnosis, double nilai_cf) {
        this.id_konsultasi = id_konsultasi;
        this.tanggal = tanggal;
        this.id_pengguna = id_pengguna;
        this.id_kendaraan = id_kendaraan;
        this.hasil_diagnosis = hasil_diagnosis;
        this.nilai_cf = nilai_cf;
    }

    public String getHasilDiagnosis() { return hasil_diagnosis; }
    public double getNilaiCf() { return nilai_cf; }
    public int getIdKonsultasi() { return id_konsultasi; }

    /**
     * Diagnosis Certainty Factor:
     * 1. CF tiap gejala = CF user x CF pakar
     * 2. CF gabungan: CFcombine = CF1 + CF2 x (1 - CF1)
     * 3. Kerusakan dengan CF tertinggi menjadi hasil diagnosis
     */
    public void mulaiDiagnosis(List<DetailKonsultasi> gejalaDipilih,
                               List<BasisPengetahuan> basis,
                               Map<Integer, Kerusakan> daftarKerusakan) {
        Map<Integer, Double> cfPerKerusakan = new HashMap<>();

        for (DetailKonsultasi d : gejalaDipilih) {
            for (BasisPengetahuan b : basis) {
                if (b.getIdGejala() == d.getIdGejala()) {
                    double cfBaru = b.hitungCF(d.getCfUser());
                    Double cfLama = cfPerKerusakan.get(b.getIdKerusakan());
                    double gabungan = (cfLama == null) ? cfBaru : cfLama + cfBaru * (1 - cfLama);
                    cfPerKerusakan.put(b.getIdKerusakan(), gabungan);
                }
            }
        }

        if (cfPerKerusakan.isEmpty()) {
            hasil_diagnosis = "Tidak ada kerusakan yang cocok";
            nilai_cf = 0;
            return;
        }

        int idTerbaik = -1;
        double cfTerbaik = -1;
        for (Map.Entry<Integer, Double> e : cfPerKerusakan.entrySet()) {
            if (e.getValue() > cfTerbaik) {
                cfTerbaik = e.getValue();
                idTerbaik = e.getKey();
            }
        }
        hasil_diagnosis = daftarKerusakan.get(idTerbaik).getNamaKerusakan();
        nilai_cf = cfTerbaik;
    }

    public void simpanHasil() {
        System.out.println("Hasil konsultasi " + id_konsultasi + " tersimpan: "
                + hasil_diagnosis + " (CF = " + String.format("%.2f", nilai_cf) + ")");
    }
}
