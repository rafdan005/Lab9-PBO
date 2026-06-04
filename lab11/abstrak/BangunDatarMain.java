package abstrak;

public class BangunDatarMain {
    public static void main(String[] args) {

        Kotak kotak = new Kotak(4, 5);
        System.out.println("=== KOTAK (panjang=4, lebar=5) ===");
        System.out.println("Jumlah sisi : " + kotak.getJumlahSisi());
        System.out.println("Luas        : " + kotak.getLuas());
        System.out.println("Keliling    : " + kotak.getKeliling());

        System.out.println();

        Segitiga segitiga = new Segitiga(3, 4);
        System.out.println("=== SEGITIGA (alas=3, tinggi=4) ===");
        System.out.println("Jumlah sisi : " + segitiga.getJumlahSisi());
        System.out.println("Luas        : " + segitiga.getLuas());
        System.out.printf("Keliling    : %.2f%n", segitiga.getKeliling());
    }
}
