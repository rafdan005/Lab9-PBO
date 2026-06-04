package abstrak;

public class Mobil extends Kendaraan {
    int jumlahPintu;

    public Mobil(String nama, int tahun, int jumlahPintu) {
        super(nama, tahun);
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public void jenis() {
        System.out.println("Jenis: Mobil dengan " + jumlahPintu + " pintu");
    }
}
