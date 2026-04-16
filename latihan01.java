import java.util.TreeSet; // mengimport class TreeSet dari package java.util

public class latihan01 {
    public static void main(String[] args) {

        // Membuat objek TreeSet bernama daftarBuku
        // TreeSet dipilih karena otomatis menghapus duplikat dan mengurutkan secara abjad
        TreeSet<String> daftarBuku = new TreeSet<>();

        // Menambahkan data buku ke dalam daftarBuku menggunakan method add()
        daftarBuku.add("Dilan 1990");
        daftarBuku.add("Laskar Pelangi");
        daftarBuku.add("Mahaguru");
        daftarBuku.add("Mengejar Matahari");
        daftarBuku.add("Dilan 1991");
        daftarBuku.add("Milea");
        daftarBuku.add("Perahu Kertas");
        daftarBuku.add("Laskar Pelangi");  // duplikat, akan diabaikan otomatis oleh TreeSet
        daftarBuku.add("Perahu Kertas");   // duplikat, akan diabaikan otomatis oleh TreeSet

        // Menampilkan judul daftar buku
        System.out.println("Daftar Buku:");

        // Membuat variabel nomor sebagai counter penomoran, dimulai dari 1
        int nomor = 1;

        // Melakukan iterasi (perulangan) menggunakan for-each
        // Variabel buku akan menyimpan setiap elemen dari daftarBuku satu per satu
        for (String buku : daftarBuku) {
            // Menampilkan nomor urut dan nama buku
            System.out.println(nomor + ". " + buku);

            // Menambah nilai nomor sebesar 1 setiap perulangan
            nomor++;
        }
    }
}