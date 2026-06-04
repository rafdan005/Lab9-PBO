package abstrak;

public class KendaraanMain {
    public static void main(String[] args) {

        Sepeda sepeda1 = new Sepeda("Yamaha Mio", 2022, true);
        sepeda1.info();
        sepeda1.jenis();

        System.out.println("---");

        Sepeda sepeda2 = new Sepeda("Polygon Xtrada", 2021, false);
        sepeda2.info();
        sepeda2.jenis();

    }
}