package pbo_2310010538;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class DataKelahiran {
    private Connection conn;

    public DataKelahiran() {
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
        public String autoNumber() {
            String noBaru = "SKK-001";
            try {
                String sql = "SELECT NoSkKelahiran FROM datakelahiran ORDER BY NoSkKelahiran DESC LIMIT 1";
                java.sql.Connection conn = Koneksi.getConnection();
                java.sql.Statement stm = conn.createStatement();
                java.sql.ResultSet rs = stm.executeQuery(sql);

                if (rs.next()) {
                    String noLama = rs.getString("NoSkKelahiran").substring(4); // ambil angka saja
                    int next = Integer.parseInt(noLama) + 1;
                    noBaru = String.format("SKK-%03d", next); // format SKK-001, SKK-002, dst
                }
            } catch (Exception e) {
                System.out.println("Error auto number: " + e.getMessage());
            }
            return noBaru;      
    }
    

    // === SIMPAN DATA ===
    public void simpan(String NoSkKelahiran, java.sql.Date Tgl, String NmAnak, java.sql.Date TglLahir,
                       String TptLahir, String JK, String GolDar, String Agama, 
                       String AnakKe, String NikAyah, String NikIbu) {
        try {
            String sql = "INSERT INTO datakelahiran (NoSkKelahiran, Tgl, NmAnak, TglLahir, TptLahir, JK, GolDar, Agama, AnakKe, NikAyah, NikIbu) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSkKelahiran);
            ps.setDate(2, Tgl);
            ps.setString(3, NmAnak);
            ps.setDate(4, TglLahir);
            ps.setString(5, TptLahir);
            ps.setString(6, JK);
            ps.setString(7, GolDar);
            ps.setString(8, Agama);
            ps.setString(9, AnakKe);
            ps.setString(10, NikAyah);
            ps.setString(11, NikIbu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kelahiran berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + e);
        }
    }

    // === UBAH DATA ===
    public void ubah(String NoSkKelahiran, java.sql.Date Tgl, String NmAnak, java.sql.Date TglLahir,
                     String TptLahir, String JK, String GolDar, String Agama, 
                     String AnakKe, String NikAyah, String NikIbu) {
        try {
            String sql = "UPDATE datakelahiran SET Tgl=?, NmAnak=?, TglLahir=?, TptLahir=?, JK=?, GolDar=?, Agama=?, AnakKe=?, NikAyah=?, NikIbu=? WHERE NoSkKelahiran=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSkKelahiran);
            ps.setDate(2, Tgl);
            ps.setString(3, NmAnak);
            ps.setDate(4, TglLahir);
            ps.setString(5, TptLahir);
            ps.setString(6, JK);
            ps.setString(7, GolDar);
            ps.setString(8, Agama);
            ps.setString(9, AnakKe);
            ps.setString(10, NikAyah);
            ps.setString(11, NikIbu);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kelahiran berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal ubah: " + e);
        }
    }

    // === HAPUS DATA ===
    public void hapus(String NoSkKelahiran) {
        try {
            String sql = "DELETE FROM datakelahiran WHERE NoSkKelahiran=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, NoSkKelahiran);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kelahiran berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e);
        }
    }

    // === TAMPILKAN DATA KE TABEL ===
    public void tampil(JTable table) {
        try {
            String sql = "SELECT * FROM datakelahiran";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();
            int kolom = meta.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();

            for (int i = 1; i <= kolom; i++) {
                model.addColumn(meta.getColumnName(i));
            }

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
