import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        BangunDatar bd;
        Scanner inputan = new Scanner(System.in);

        // Persegi Panjang
        SegiEmpat persegiPanjang = new SegiEmpat();
        bd = persegiPanjang;

        System.out.print("Masukkan Panjang: ");
        bd.panjang = inputan.nextDouble();

        System.out.print("Masukkan Lebar: ");
        bd.lebar = inputan.nextDouble();

        double luas = bd.luas();
        bd.cetakLuas("Persegi panjang", luas);

        // Segitiga Siku-siku
        Segitiga sikusiku = new Segitiga();
        bd = sikusiku;

        System.out.print("Masukkan Panjang: ");
        bd.panjang = inputan.nextDouble();

        System.out.print("Masukkan Tinggi: ");
        bd.tinggi = inputan.nextDouble();

        double luas1 = bd.luas(bd.panjang, bd.tinggi);
        bd.cetakLuas("Segitiga siku-siku", luas1);

        inputan.close();
    }
}
