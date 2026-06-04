package abstrak;

public class Kotak extends BangunDatar {
    private double panjang;
    private double lebar;

    public Kotak(double panjang, double lebar) {
        super(4); // persegi panjang memiliki 4 sisi
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double getPanjang() { return panjang; }
    public double getLebar()   { return lebar; }
    public void setPanjang(double p) { this.panjang = p; }
    public void setLebar(double l)   { this.lebar = l; }

    @Override
    public double getLuas() {
        return panjang * lebar;
    }

    @Override
    public double getKeliling() {
        return 2 * (panjang + lebar);
    }
}
