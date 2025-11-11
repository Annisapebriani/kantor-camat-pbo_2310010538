package pbo_2310010538;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DataKeluarga {
    private Connection conn;
    Statement st;
    ResultSet rs;

    public DataKeluarga() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost/pbo_2310010538", "root", "");
        } catch (ClassNotFoundException cnf) {
            JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan: " + cnf);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + e);
        }
    }

    // === SIMPAN DATA ===
    public void simpan(String NoKK, java.sql.Date TglTerbit, 
                       String Alamat, String RT, String Kelurahan, String KodePos) {
        try {
            String sql = "INSERT INTO datakeluarga (NoKK, TglTerbit, Alamat, RT, Kelurahan, KodePos) "
                       + "VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoKK);
            ps.setDate(2, TglTerbit);
            ps.setString(3, Alamat);
            ps.setString(4, RT);
            ps.setString(5, Kelurahan);
            ps.setString(6, KodePos);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data keluarga berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan keluarga: " + e);
        }
    }

    // === UBAH DATA ===
    public void ubah(String NoKK, java.sql.Date TglTerbit, 
                       String Alamat, String RT, String Kelurahan, String KodePos) {
        try {
            String sql = "UPDATE datakeluarga SET TglTerbit=?, Alamat=?, RT=?, Kelurahan=?, KodePos=? "
                       + "WHERE NoKK=?";
            PreparedStatement ps = conn.prepareStatement(sql);
           ps.setString(1, NoKK);
            ps.setDate(2, TglTerbit);
            ps.setString(3, Alamat);
            ps.setString(4, RT);
            ps.setString(5, Kelurahan);
            ps.setString(6, KodePos);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data keluarga berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah keluarga: " + e);
        }
    }

    // === HAPUS DATA ===
    public void hapus(String NoKK) {
        try {
            String sql = "DELETE FROM datakeluarga WHERE NoKK=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoKK);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data keluarga berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus keluarga: " + e);
        }
    }

    // === TAMPIL DATA KE TABEL ===
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM datakeluarga";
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
            JOptionPane.showMessageDialog(null, "Gagal tampil keluarga: " + e);
        }
    }
}
