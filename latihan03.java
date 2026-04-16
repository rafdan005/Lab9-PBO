import java.util.Map;
import java.util.TreeMap;

public class latihan03 {
    public static void main(String[] args) {

        // Membuat objek TreeMap dengan Key dan Value bertipe String
        TreeMap<String, String> dataPelopor = new TreeMap<>();

        // Menambahkan data ke dalam TreeMap menggunakan method put(key, value)
        dataPelopor.put("Microsoft", "Bill Gates");
        dataPelopor.put("Apple", "Steven Paul Jobs");
        dataPelopor.put("Linux", "Linux Benedict Torvalds");
        dataPelopor.put("Facebook", "Mark Zuckerberg");
        dataPelopor.put("Twitter", "Jack Dorsey");
        dataPelopor.put("Instagram", "Kevin Systrom");

        // Menampilkan data menggunakan iterasi for-each
        int nomor = 1;
        for (String key : dataPelopor.keySet()) {
            System.out.println(nomor + ". " + key.toUpperCase() + " dikembangkan oleh " + dataPelopor.get(key));
            nomor++;
        }
    }
}