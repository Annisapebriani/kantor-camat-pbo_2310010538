package pbo_2310010538;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DataPenduduk {
    private Connection conn;
    Statement st;
    ResultSet rs;

    public DataPenduduk() {
        conn = Koneksi.getConnection();
    if (conn == null) {
        JOptionPane.showMessageDialog(null, "Koneksi ke database gagal!");
        }
    }

    // === SIMPAN DATA ===
    public void simpan(String NoKK, String NIK, String Nama, java.sql.Date TanggalLahir,
                       String TempatLahir, String JenisKelamin, String GolonganDarah,
                       String Agama, String Pendidikan, String Pekerjaan, String Status) {
        try {
            String sql = "INSERT INTO datapenduduk (NoKK, NIK, Nama, TanggalLahir, TempatLahir, JenisKelamin, GolonganDarah, Agama, Pendidikan, Pekerjaan, Status) "
                       + "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoKK);
            ps.setString(2, NIK);
            ps.setString(3, Nama);
            ps.setDate(4, TanggalLahir);
            ps.setString(5, TempatLahir);
            ps.setString(6, JenisKelamin);
            ps.setString(7, GolonganDarah);
            ps.setString(8, Agama);
            ps.setString(9, Pendidikan);
            ps.setString(10, Pekerjaan);
            ps.setString(11, Status);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data penduduk berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + e.getMessage());
        }
    }

    // === UBAH DATA ===
    public void ubah(String NoKK, String NIK, String Nama, java.sql.Date TanggalLahir,
                     String TempatLahir, String JenisKelamin, String GolonganDarah,
                     String Agama, String Pendidikan, String Pekerjaan, String Status) {
        try {
            String sql = "UPDATE datapenduduk SET NoKK=?, Nama=?, TanggalLahir=?, TempatLahir=?, JenisKelamin=?,"+
                      "GolonganDarah=?, Agama=?, Pendidikan=?, Pekerjaan=?, Status=? WHERE NIK=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoKK);
            ps.setString(2, Nama);
            ps.setDate(3, TanggalLahir);
            ps.setString(4, TempatLahir);
            ps.setString(5, JenisKelamin);
            ps.setString(6, GolonganDarah);
            ps.setString(7, Agama);
            ps.setString(8, Pendidikan);
            ps.setString(9, Pekerjaan);
            ps.setString(10, Status);
            ps.setString(11, NIK);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data penduduk berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah: " + e);
        }
    }

    // === HAPUS DATA ===
    public void hapus(String NIK) {
        try {
            String sql = "DELETE FROM datapenduduk WHERE NIK=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NIK);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data penduduk berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e);
        }
    }

    // === TAMPIL DATA KE TABEL ===
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM datapenduduk";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();
            int kolom = meta.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            // buat kolom header
            for (int i = 1; i <= kolom; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            // isi data ke tabel
            while (rs.next()) {
                Object[] row = new Object[kolom];
                for (int i = 1; i <= kolom; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }

            table.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal tampil: " + e);
        }
    }
}
