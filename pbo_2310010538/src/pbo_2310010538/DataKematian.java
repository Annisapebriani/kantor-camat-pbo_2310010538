package pbo_2310010538;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DataKematian {
    private Connection conn;

    // === KONSTRUKTOR ===
    public DataKematian() {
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

    // === AUTO NUMBER ===
    public String autoNumber() {
        String noBaru = "SKM-001";
        try {
            String sql = "SELECT NoSkKematian FROM datakematian ORDER BY NoSkKematian DESC LIMIT 1";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);

            if (rs.next()) {
                String noLama = rs.getString("NoSkKematian").substring(4); // ambil angka setelah SKM-
                int next = Integer.parseInt(noLama) + 1;
                noBaru = String.format("SKM-%03d", next);
            }
        } catch (Exception e) {
            System.out.println("Error auto number: " + e.getMessage());
        }
        return noBaru;
    }

    // === SIMPAN DATA ===
    public void simpan(String NoSkKematian, java.sql.Date Tgl, String NIK, String Penyebab, 
                       String TglMeninggal, String RT, String Kelurahan) {
        try {
            String sql = "INSERT INTO datakematian (NoSkKematian, Tgl, NIK, Penyebab, TglMeninggal, RT, Kelurahan) "
                       + "VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSkKematian);
            ps.setDate(2, Tgl);
            ps.setString(3, NIK);
            ps.setString(4, Penyebab);
            ps.setString(5, TglMeninggal);
            ps.setString(6, RT);
            ps.setString(7, Kelurahan);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan data kematian: " + e.getMessage());
        }
    }

    // === UBAH DATA ===
    public void ubah(String NoSkKematian, java.sql.Date Tgl, String NIK, String Penyebab, 
                     String TglMeninggal, String RT, String Kelurahan) {
        try {
            String sql = "UPDATE datakematian SET Tgl=?, NIK=?, Penyebab=?, TglMeninggal=?, RT=?, Kelurahan=? "
                       + "WHERE NoSkKematian=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Tgl);
            ps.setString(2, NIK);
            ps.setString(3, Penyebab);
            ps.setString(4, TglMeninggal);
            ps.setString(5, RT);
            ps.setString(6, Kelurahan);
            ps.setString(7, NoSkKematian);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah data kematian: " + e);
        }
    }

    // === HAPUS DATA ===
    public void hapus(String NoSkKematian) {
        try {
            String sql = "DELETE FROM datakematian WHERE NoSkKematian=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSkKematian);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus data kematian: " + e);
        }
    }

    // === TAMPILKAN DATA KE TABEL ===
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM datakematian";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();
            int kolom = meta.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            // Buat kolom header
            for (int i = 1; i <= kolom; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            // Isi data ke tabel
            while (rs.next()) {
                Object[] row = new Object[kolom];
                for (int i = 1; i <= kolom; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }

            table.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal tampil data kematian: " + e);
        }
    }
}
