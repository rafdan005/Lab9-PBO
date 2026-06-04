package abstrak;

public abstract class BangunDatar {
    private int jumlahSisi;
    private int x;
    private int y;

    public BangunDatar(int sisi) {
        this.jumlahSisi = sisi;
    }

    public void pindahkan(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("Dipindahkan ke koordinat (" + x + ", " + y + ")");
    }

    public void draw() {
        System.out.println("Menggambar bangun datar di (" + x + ", " + y + ")");
    }

    public void resize() {
        System.out.println("Resize bangun datar");
    }

    public int getJumlahSisi() {
        return jumlahSisi;
    }

    public abstract double getLuas();
    public abstract double getKeliling();
}
