package abstrak;

public class Sepeda extends Kendaraan {
    boolean isAuto;

    public Sepeda(String nama, int tahun, boolean isAuto) {
        super(nama, tahun);
        this.isAuto = isAuto;
    }

    @Override
    public void jenis() {
        if (isAuto) {
            System.out.println("Jenis: Sepeda otomatis");
        } else {
            System.out.println("Jenis: Sepeda kayuh");
        }
    }
}
