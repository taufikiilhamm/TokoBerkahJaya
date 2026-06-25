package dao;

import app.Koneksi;
import model.Barang;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tb_barang
 */
public class BarangDAO {

    public List<Barang> getAll() {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT b.*, k.nama_kategori FROM tb_barang b " +
                     "JOIN tb_kategori k ON b.id_kategori = k.id_kategori " +
                     "ORDER BY b.id_barang";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Barang b = mapResultSet(rs);
                list.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Barang getById(String id) {
        String sql = "SELECT b.*, k.nama_kategori FROM tb_barang b " +
                     "JOIN tb_kategori k ON b.id_kategori = k.id_kategori " +
                     "WHERE b.id_barang = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Barang b) {
        String sql = "INSERT INTO tb_barang (id_barang, id_kategori, nama_barang, satuan, harga_jual, stok) VALUES (?,?,?,?,?,?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getIdBarang());
            ps.setString(2, b.getIdKategori());
            ps.setString(3, b.getNamaBarang());
            ps.setString(4, b.getSatuan());
            ps.setDouble(5, b.getHargaJual());
            ps.setInt(6, b.getStok());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Barang b) {
        String sql = "UPDATE tb_barang SET id_kategori=?, nama_barang=?, satuan=?, harga_jual=?, stok=? WHERE id_barang=?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getIdKategori());
            ps.setString(2, b.getNamaBarang());
            ps.setString(3, b.getSatuan());
            ps.setDouble(4, b.getHargaJual());
            ps.setInt(5, b.getStok());
            ps.setString(6, b.getIdBarang());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM tb_barang WHERE id_barang = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Barang> search(String keyword) {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT b.*, k.nama_kategori FROM tb_barang b " +
                     "JOIN tb_kategori k ON b.id_kategori = k.id_kategori " +
                     "WHERE b.id_barang LIKE ? OR b.nama_barang LIKE ? OR k.nama_kategori LIKE ? " +
                     "ORDER BY b.id_barang";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStok(String idBarang, int qty, Connection conn) throws SQLException {
        String sql = "UPDATE tb_barang SET stok = stok - ? WHERE id_barang = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, qty);
        ps.setString(2, idBarang);
        return ps.executeUpdate() > 0;
    }

    public String generateId() {
    String sql = "SELECT id_barang FROM tb_barang ORDER BY CAST(id_barang AS UNSIGNED) DESC LIMIT 1";

    try (Connection conn = Koneksi.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        if (rs.next()) {
            String lastId = rs.getString("id_barang");

            if (lastId != null && !lastId.isEmpty()) {
                int num = Integer.parseInt(lastId);
                return String.format("%03d", num + 1);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return "001";
}

    public int getTotal() {
        String sql = "SELECT COUNT(*) AS total FROM tb_barang";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Barang mapResultSet(ResultSet rs) throws SQLException {
        Barang b = new Barang();
        b.setIdBarang(rs.getString("id_barang"));
        b.setIdKategori(rs.getString("id_kategori"));
        b.setNamaBarang(rs.getString("nama_barang"));
        b.setSatuan(rs.getString("satuan"));
        b.setHargaJual(rs.getDouble("harga_jual"));
        b.setStok(rs.getInt("stok"));
        b.setNamaKategori(rs.getString("nama_kategori"));
        return b;
    }
}
