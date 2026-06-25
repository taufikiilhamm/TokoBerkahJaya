package dao;

import app.Koneksi;
import model.DetailPenjualan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tb_detail_penjualan
 */
public class DetailPenjualanDAO {

    public boolean insert(DetailPenjualan d, Connection conn) throws SQLException {
        String sql = "INSERT INTO tb_detail_penjualan (id_jual, id_barang, harga_satuan, jumlah_beli, subtotal) VALUES (?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, d.getIdJual());
        ps.setString(2, d.getIdBarang());
        ps.setDouble(3, d.getHargaSatuan());
        ps.setInt(4, d.getJumlahBeli());
        ps.setDouble(5, d.getSubtotal());
        return ps.executeUpdate() > 0;
    }

    public List<DetailPenjualan> getByIdJual(int idJual) {
        List<DetailPenjualan> list = new ArrayList<>();
        String sql = "SELECT d.*, b.nama_barang FROM tb_detail_penjualan d " +
                     "JOIN tb_barang b ON d.id_barang = b.id_barang " +
                     "WHERE d.id_jual = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idJual);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetailPenjualan d = new DetailPenjualan();
                d.setIdDetail(rs.getInt("id_detail"));
                d.setIdJual(rs.getInt("id_jual"));
                d.setIdBarang(rs.getString("id_barang"));
                d.setHargaSatuan(rs.getDouble("harga_satuan"));
                d.setJumlahBeli(rs.getInt("jumlah_beli"));
                d.setSubtotal(rs.getDouble("subtotal"));
                d.setNamaBarang(rs.getString("nama_barang"));
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Object[]> getTop5ProdukTerlaris() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT b.nama_barang, b.satuan, SUM(d.jumlah_beli) AS total_terjual " +
                     "FROM tb_detail_penjualan d " +
                     "JOIN tb_barang b ON d.id_barang = b.id_barang " +
                     "GROUP BY d.id_barang, b.nama_barang, b.satuan " +
                     "ORDER BY total_terjual DESC LIMIT 5";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString("nama_barang"),
                    rs.getInt("total_terjual"),
                    rs.getString("satuan")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
