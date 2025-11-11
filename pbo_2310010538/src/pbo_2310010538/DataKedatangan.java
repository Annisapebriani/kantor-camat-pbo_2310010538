package pbo_2310010538;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class DataKedatangan {
    private Connection conn;
    Statement st;
    ResultSet rs;

    public DataKedatangan() {
        conn = Koneksi.getConnection();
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
    public void simpan(String NoSKKedatangan, java.sql.Date Tgl, String NIK, String AlamatAsal, 
                       String RT, String Kelurahan, String KodePos) {
        try {
            String sql = "INSERT INTO datakedatangan (NoSKKedatangan, Tgl, NIK, AlamatAsal, RT, Kelurahan, KodePos) VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSKKedatangan);
            ps.setDate(2, Tgl);
            ps.setString(3, NIK);
            ps.setString(4, AlamatAsal);
            ps.setString(5, RT);
            ps.setString(6, Kelurahan);
            ps.setString(7, KodePos);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pendatang berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + e.getMessage());
            e.printStackTrace();

        }
    }

    // === UBAH DATA ===
    public void ubah(String NoSKKedatangan, java.sql.Date Tgl, String NIK, String AlamatAsal, 
                     String RT, String Kelurahan, String KodePos) {
        try {
            String sql = "UPDATE datakedatangan SET Tgl=?, NIK=?, AlamatAsal=?, RT=?, Kelurahan=?, KodePos=? WHERE NoSKKedatangan=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Tgl);
            ps.setString(2, NIK);
            ps.setString(3, AlamatAsal);
            ps.setString(4, RT);
            ps.setString(5, Kelurahan);
            ps.setString(6, KodePos);
            ps.setString(7, NoSKKedatangan);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pendatang berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah: " + e);
        }
    }

    // === HAPUS DATA ===
    public void hapus(String NoSKKedatangan) {
        try {
            String sql = "DELETE FROM datakedatangan WHERE NoSKKedatangan=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSKKedatangan);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pendatang berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e);
        }
    }

    // === TAMPIL DATA KE TABEL ===
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM datakedatangan";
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
