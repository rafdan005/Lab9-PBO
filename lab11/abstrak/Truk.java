package abstrak;

public class Truk extends Kendaraan {
    double kapasitasMuatan;

    public Truk(String nama, int tahun, double kapasitasMuatan) {
        super(nama, tahun);
        this.kapasitasMuatan = kapasitasMuatan;
    }

    @Override
    public void jenis() {
        System.out.println("Jenis: Truk dengan kapasitas muatan " + kapasitasMuatan + " ton");
    }
}
