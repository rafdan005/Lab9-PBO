import java.util.TreeSet;

public class latihan02 {
    public static void main(String[] args) {

        // === Dari No. 1 ===
        TreeSet<String> daftarBuku = new TreeSet<>();
        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");
        daftarBuku.add("Laskar Pelangi");  // duplikat
        daftarBuku.add("Perahu Kertas");   // duplikat

        // Tampilkan daftar awal
        System.out.println("Daftar Buku secara Urut:");
        int nomor = 1;
        for (String buku : daftarBuku) {
            System.out.println(nomor + ". " + buku);
            nomor++;
        }

        // === Tambahan No. 2 ===

        // Cek apakah buku "Mahaguru" ada
        if (daftarBuku.contains("Mahaguru")) {
            System.out.println("\nBuku Mahaguru ada");
            daftarBuku.remove("Mahaguru"); // hapus karena dipinjam
        } else {
            System.out.println("\nBuku Mahaguru tidak ada");
        }

        // Tampilkan daftar setelah Mahaguru dipinjam (for tanpa index)
        System.out.println("\nDaftar Buku setelah Mahaguru dipinjam:");
        int nomor2 = 1;
        for (String buku : daftarBuku) {
            System.out.println(nomor2 + ". " + buku);
            nomor2++;
        }
    }
}