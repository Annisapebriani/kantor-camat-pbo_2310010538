package pbo_2310010538;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class Admin {
    private Connection conn;

    public Admin() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost/pbo_2310010538", "root", "");
        } catch (ClassNotFoundException cnf) {
            JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan: " + cnf);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + e);
        }
    }
    public boolean login(String username, String password) {
        try {
            String sql = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true jika ada data cocok
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error login: " + e);
            return false;
        }
    }

    // SIMPAN
    public void simpan(String username, String password) {
        try {
            String sql = "INSERT INTO admin (username, password) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data admin disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + e);
        }
    }

    // UBAH
    public void ubah(String username, String password) {
        try {
            String sql = "UPDATE admin SET password=? WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, password);
            ps.setString(2, username);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data admin diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah: " + e);
        }
    }

    // HAPUS
    public void hapus(String username) {
        try {
            String sql = "DELETE FROM admin WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data admin dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e);
        }
    }

    // TAMPIL
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM admin";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();
            int kolom = meta.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            for (int i = 1; i <= kolom; i++) model.addColumn(meta.getColumnName(i));
            while (rs.next()) {
                Object[] row = new Object[kolom];
                for (int i = 1; i <= kolom; i++) row[i - 1] = rs.getObject(i);
                model.addRow(row);
            }
            table.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal tampil: " + e);
        }
    }
}
