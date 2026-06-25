package dao;

import app.Koneksi;
import model.Kategori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tb_kategori
 */
public class KategoriDAO {

    public List<Kategori> getAll() {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_kategori ORDER BY id_kategori";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Kategori k = new Kategori();
                k.setIdKategori(rs.getString("id_kategori"));
                k.setNamaKategori(rs.getString("nama_kategori"));
                list.add(k);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Kategori getById(String id) {
        String sql = "SELECT * FROM tb_kategori WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Kategori k = new Kategori();
                k.setIdKategori(rs.getString("id_kategori"));
                k.setNamaKategori(rs.getString("nama_kategori"));
                return k;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Kategori k) {
        String sql = "INSERT INTO tb_kategori (id_kategori, nama_kategori) VALUES (?, ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getIdKategori());
            ps.setString(2, k.getNamaKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Kategori k) {
        String sql = "UPDATE tb_kategori SET nama_kategori = ? WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getNamaKategori());
            ps.setString(2, k.getIdKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM tb_kategori WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Kategori> search(String keyword) {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_kategori WHERE id_kategori LIKE ? OR nama_kategori LIKE ? ORDER BY id_kategori";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Kategori k = new Kategori();
                k.setIdKategori(rs.getString("id_kategori"));
                k.setNamaKategori(rs.getString("nama_kategori"));
                list.add(k);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean isNameExists(String nama) {
        String sql = "SELECT * FROM tb_kategori WHERE LOWER(nama_kategori) = LOWER(?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateId() {
    String sql = "SELECT id_kategori FROM tb_kategori ORDER BY CAST(id_kategori AS UNSIGNED) DESC LIMIT 1";

    try (Connection conn = Koneksi.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        if (rs.next()) {
            String lastId = rs.getString("id_kategori");

            if (lastId != null && !lastId.trim().isEmpty()) {
                int num = Integer.parseInt(lastId);
                return String.valueOf(num + 1);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return "1";
}

    public int getTotal() {
        String sql = "SELECT COUNT(*) AS total FROM tb_kategori";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
