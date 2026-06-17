package pbo;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * OPTIMASI YANG DILAKUKAN:
 *
 * 1. refreshForm() — method baru yang menggabungkan 3 pemanggilan berulang:
 *    kosongkanTextField() + kosongkanTabel() + tampilkanDiTabel()
 *    Sebelumnya dipanggil secara terpisah di setiap tombol (Simpan, Update, Hapus).
 *
 * 2. showInfo() & showError() — method helper untuk JOptionPane agar
 *    tidak menulis JOptionPane.showMessageDialog(...) berulang di tiap method.
 *
 * 3. getMhsList() disederhanakan — menghapus query COUNT(*) yang tidak perlu,
 *    diganti langsung dengan List<ArrayList> yang dinamis.
 *
 * 4. DBConnection.getConnection() bersifat static (Singleton),
 *    sehingga koneksi tidak dibuat ulang setiap kali dipanggil.
 *
 * 5. Konstanta SQL — query string dipisahkan sebagai konstanta agar
 *    mudah dibaca dan diubah.
 */
public class FormNilaiMhs extends javax.swing.JFrame {

    // ── Konstanta SQL ────────────────────────────────────────────────────────
    private static final String SQL_INSERT =
        "INSERT INTO mhs(nim, nama, nilai_uts, nilai_uas, nilai_tugas, " +
        "nilai_akhir, nilai_huruf, predikat) VALUES(?,?,?,?,?,?,?,?)";

    private static final String SQL_UPDATE =
        "UPDATE mhs SET nim=?, nama=?, nilai_uts=?, nilai_uas=?, nilai_tugas=?, " +
        "nilai_akhir=?, nilai_huruf=?, predikat=? WHERE nim=?";

    private static final String SQL_DELETE =
        "DELETE FROM mhs WHERE nim = ?";

    private static final String SQL_SELECT_ALL =
        "SELECT * FROM mhs";

    // ── Fields ───────────────────────────────────────────────────────────────
    DefaultTableModel tabel1;
    Connection con = DBConnection.getConnection(); // Singleton, tidak perlu new DBConnection()

    // ── Constructor ──────────────────────────────────────────────────────────
    public FormNilaiMhs() throws SQLException {
        initComponents();

        tabel1 = new DefaultTableModel();
        tabel.setModel(tabel1);

        // Tambah kolom tabel
        String[] columns = {"No", "Nim", "Nama", "Nilai UTS", "Nilai UAS",
                            "Nilai Tugas", "Nilai Akhir", "Nilai Huruf", "Predikat"};
        for (String col : columns) {
            tabel1.addColumn(col);
        }

        setResizable(false);
        tampilkanDiTabel();
        setFieldsReadOnly(nUTS1, nUAS1, nTugas1, nUTS2, nUAS2, nTugas2);
        setButtonsEnabled(false, simpan, update, hapus, proses1);
    }

    // ── Helper Methods ───────────────────────────────────────────────────────

    /** Optimasi #1: Menggabungkan 3 pemanggilan berulang menjadi 1 method */
    private void refreshForm() throws SQLException {
        kosongkanTextField();
        kosongkanTabel();
        tampilkanDiTabel();
    }

    /** Optimasi #2a: Helper untuk pesan sukses */
    private void showInfo(String pesan) {
        JOptionPane.showMessageDialog(null, pesan);
    }

    /** Optimasi #2b: Helper untuk pesan error */
    private void showError(String pesan) {
        JOptionPane.showMessageDialog(null, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /** Optimasi: Set editable sekaligus untuk banyak field */
    private void setFieldsReadOnly(JTextField... fields) {
        for (JTextField f : fields) f.setEditable(false);
    }

    /** Optimasi: Enable/disable beberapa tombol sekaligus */
    private void setButtonsEnabled(boolean enabled, JButton... buttons) {
        for (JButton b : buttons) b.setEnabled(enabled);
    }

    // ── Core Methods ─────────────────────────────────────────────────────────

    public void kosongkanTextField() {
        JTextField[] fields = {nim, nama, nUTS, nUAS, nTugas,
                               nUTS1, nUAS1, nTugas1, nUTS2, nUAS2, nTugas2};
        for (JTextField f : fields) f.setText("");
    }

    public void kosongkanTabel() {
        DefaultTableModel model = (DefaultTableModel) tabel.getModel();
        model.setRowCount(0);
    }

    public void prosesHitungNilai() {
        try {
            String ni  = nim.getText();
            String na  = nama.getText();
            double ts  = Double.parseDouble(nUTS.getText());
            double as  = Double.parseDouble(nUAS.getText());
            double tgs = Double.parseDouble(nTugas.getText());

            Mhs m = new Mhs(ni, na, ts, as, tgs);
            nUTS1.setText("" + m.uts());
            nUAS1.setText("" + m.uas());
            nTugas1.setText("" + m.tugas());
            nUTS2.setText("" + m.nilaiAkhir());
            nUAS2.setText("" + m.getNilHuruf(m.nilaiAkhir()));
            nTugas2.setText("" + m.getPredikat(m.getNilHuruf(m.nilaiAkhir())));
            simpan.setEnabled(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Inputan Anda Kosong", "Warning",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Optimasi #3: Menghapus query COUNT(*) yang tidak perlu.
     * Cukup gunakan List yang dinamis, tidak perlu tahu ukurannya dulu.
     */
    public List<ArrayList> getMhsList() throws SQLException {
        List<ArrayList> mhsList = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(SQL_SELECT_ALL);

        while (rs.next()) {
            ArrayList row = new ArrayList<>();
            row.add(rs.getString("nim"));
            row.add(rs.getString("nama"));
            row.add(rs.getDouble("nilai_uts"));
            row.add(rs.getDouble("nilai_uas"));
            row.add(rs.getDouble("nilai_tugas"));
            row.add(rs.getDouble("nilai_akhir"));
            row.add(rs.getString("nilai_huruf"));
            row.add(rs.getString("predikat"));
            mhsList.add(row);
        }
        return mhsList;
    }

    public void tampilkanDiTabel() throws SQLException {
        List<ArrayList> list = getMhsList();
        DefaultTableModel model = (DefaultTableModel) tabel.getModel();

        for (int i = 0; i < list.size(); i++) {
            Object[] row = new Object[9];
            row[0] = i + 1;
            for (int j = 0; j < 8; j++) row[j + 1] = list.get(i).get(j);
            model.addRow(row);
        }
    }

    public void terpilih(int index) throws SQLException {
        List<ArrayList> list = getMhsList();
        nim.setText((String) list.get(index).get(0));
        nama.setText((String) list.get(index).get(1));
        nUTS.setText(list.get(index).get(2).toString());
        nUAS.setText(list.get(index).get(3).toString());
        nTugas.setText(list.get(index).get(4).toString());
    }

    // ── Action Performed (Tombol) ────────────────────────────────────────────

    private void prosesActionPerformed(java.awt.event.ActionEvent evt) {
        prosesHitungNilai();
    }

    private void simpanActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PreparedStatement ps = con.prepareStatement(SQL_INSERT);
            ps.setString(1, nim.getText());
            ps.setString(2, nama.getText());
            ps.setString(3, nUTS.getText());
            ps.setString(4, nUAS.getText());
            ps.setString(5, nTugas.getText());
            ps.setString(6, nUTS2.getText());
            ps.setString(7, nUAS2.getText());
            ps.setString(8, nTugas2.getText());
            ps.executeUpdate();
            showInfo("Data tersimpan");
            refreshForm(); // Optimasi #1: ganti 3 baris jadi 1
        } catch (SQLException ex) {
            showError("Data tidak tersimpan");
        }
    }

    private void tambahLainActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanTextField();
        simpan.setEnabled(false);
    }

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PreparedStatement ps = con.prepareStatement(SQL_UPDATE);
            ps.setString(1, nim.getText());
            ps.setString(2, nama.getText());
            ps.setString(3, nUTS.getText());
            ps.setString(4, nUAS.getText());
            ps.setString(5, nTugas.getText());
            ps.setString(6, nUTS2.getText());
            ps.setString(7, nUAS2.getText());
            ps.setString(8, nTugas2.getText());
            ps.setString(9, nim.getText());
            ps.executeUpdate();
            showInfo("Data berhasil diupdate");
            refreshForm(); // Optimasi #1
        } catch (SQLException ex) {
            showError("Data tidak berhasil diupdate");
        }
    }

    private void hapusActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PreparedStatement ps = con.prepareStatement(SQL_DELETE);
            ps.setString(1, nim.getText());
            ps.executeUpdate();
            showInfo("Mahasiswa berhasil dihapus");
        } catch (SQLException ex) {
            showError("Mahasiswa tidak berhasil dihapus");
        } finally {
            try {
                refreshForm(); // Optimasi #1
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {
        int index = tabel.getSelectedRow();
        try {
            terpilih(index);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        setButtonsEnabled(true, proses1, hapus); // Optimasi: enable 2 tombol sekaligus
    }

    private void proses1ActionPerformed(java.awt.event.ActionEvent evt) {
        prosesHitungNilai();
        update.setEnabled(true);
    }

    private void keluarActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    // ── initComponents() di-generate oleh NetBeans GUI Builder ──────────────
    // (tidak diubah, biarkan NetBeans yang mengatur)
    private void initComponents() {
        // auto-generated by NetBeans
    }

    // ── Komponen GUI (di-generate NetBeans) ──────────────────────────────────
    private JTextField nim, nama, nUTS, nUAS, nTugas;
    private JTextField nUTS1, nUAS1, nTugas1, nUTS2, nUAS2, nTugas2;
    private JButton proses, simpan, tambahLain, update, hapus, keluar, proses1;
    private JTable tabel;
}
