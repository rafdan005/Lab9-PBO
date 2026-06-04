package implementasi;

import abstrak.BangunDatar;

public class Kotak extends BangunDatar implements Resizeable {
    private double panjang;
    private double lebar;

    public Kotak(double panjang, double lebar) {
        super(4);
        this.panjang = panjang;
        this.lebar = lebar;
    }

    /**
     * Memperbesar/memperkecil ukuran kotak sebesar faktor x.
     * Contoh: resize(2) → panjang dan lebar menjadi 2x lipat.
     */
    @Override
    public void resize(double x) {
        panjang = panjang * x;
        lebar   = lebar * x;
        System.out.println("Resize " + x + "x → panjang=" + panjang + ", lebar=" + lebar);
    }

    @Override
    public double getLuas() {
        return panjang * lebar;
    }

    @Override
    public double getKeliling() {
        return 2 * (panjang + lebar);
    }

    public double getPanjang() { return panjang; }
    public double getLebar()   { return lebar; }
}
