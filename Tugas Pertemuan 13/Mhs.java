package pbo;

/**
 * Class Mhs — tidak banyak berubah dari aslinya,
 * hanya ditambahkan komentar dan sedikit perapian.
 */
public class Mhs {

    private String nim;
    private String nama;
    private double nilaiUTS;
    private double nilaiUAS;
    private double nilaiTugas;

    public Mhs(String nim, String nama, double nilaiUTS, double nilaiUAS, double nilaiTugas) {
        this.nim       = nim;
        this.nama      = nama;
        this.nilaiUTS  = nilaiUTS;
        this.nilaiUAS  = nilaiUAS;
        this.nilaiTugas = nilaiTugas;
    }

    // Bobot: UTS 30%, UAS 40%, Tugas 30%
    public double uts()   { return nilaiUTS  * 0.30; }
    public double uas()   { return nilaiUAS  * 0.40; }
    public double tugas() { return nilaiTugas * 0.30; }

    public double nilaiAkhir() {
        return uts() + uas() + tugas();
    }

    public String getNilHuruf(double nilaiAkhir) {
        if (nilaiAkhir >= 85) return "A";
        if (nilaiAkhir >= 70) return "B";
        if (nilaiAkhir >= 60) return "C";
        if (nilaiAkhir >= 50) return "D";
        return "E";
    }

    public String getPredikat(String nilaiHuruf) {
        switch (nilaiHuruf) {
            case "A": return "Sangat Memuaskan";
            case "B": return "Memuaskan";
            case "C": return "Cukup";
            case "D": return "Kurang";
            default:  return "Tidak Lulus";
        }
    }

    // Getter
    public String getNim()   { return nim; }
    public String getNama()  { return nama; }
}
