package abstrak;

public abstract class Kendaraan {
    String nama;
    int tahun;

    public Kendaraan(String nama, int tahun) {
        this.nama = nama;
        this.tahun = tahun;
    }

    public abstract void jenis();

    public void info() {
        System.out.println("Nama: " + nama + ", Tahun: " + tahun);
    }
}
