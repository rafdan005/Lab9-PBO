package implementasi;

public class ResizeableMain {
    public static void main(String[] args) {

        // a. Mendefinisikan objek kotak (panjang=4, lebar=5)
        Kotak kotak = new Kotak(4, 5);

        // b. Cetak luas dan keliling sebelum resize
        System.out.println("=== SEBELUM RESIZE ===");
        System.out.println("Panjang  : " + kotak.getPanjang());
        System.out.println("Lebar    : " + kotak.getLebar());
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());

        System.out.println();

        // c. Ubah ukuran 2x dari semula
        kotak.resize(2);

        System.out.println();

        // d. Cetak kembali luas dan keliling sesudah resize
        System.out.println("=== SESUDAH RESIZE 2x ===");
        System.out.println("Panjang  : " + kotak.getPanjang());
        System.out.println("Lebar    : " + kotak.getLebar());
        System.out.println("Luas     : " + kotak.getLuas());
        System.out.println("Keliling : " + kotak.getKeliling());
    }
}
