package dao;

import app.Koneksi;
import model.Penjualan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tb_penjualan
 */
public class PenjualanDAO {

    public int insert(Penjualan p, Connection conn) throws SQLException {
        String sql = "INSERT INTO tb_penjualan (no_faktur, tgl_transaksi, id_customer, total_bayar, id_user) VALUES (?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, p.getNoFaktur());
        ps.setString(2, p.getTglTransaksi());
        ps.setString(3, p.getIdCustomer());
        ps.setDouble(4, p.getTotalBayar());
        ps.setInt(5, p.getIdUser());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1);
        }
        return -1;
    }

    public List<Penjualan> getAll() {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, c.nama_customer, u.nama_lengkap AS nama_user, " +
                     "(SELECT COUNT(*) FROM tb_detail_penjualan d WHERE d.id_jual = p.id_jual) AS jumlah_item " +
                     "FROM tb_penjualan p " +
                     "JOIN tb_customer c ON p.id_customer = c.id_customer " +
                     "JOIN tb_user u ON p.id_user = u.id_user " +
                     "ORDER BY p.id_jual DESC";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Penjualan> search(String keyword) {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, c.nama_customer, u.nama_lengkap AS nama_user, " +
                     "(SELECT COUNT(*) FROM tb_detail_penjualan d WHERE d.id_jual = p.id_jual) AS jumlah_item " +
                     "FROM tb_penjualan p " +
                     "JOIN tb_customer c ON p.id_customer = c.id_customer " +
                     "JOIN tb_user u ON p.id_user = u.id_user " +
                     "WHERE p.no_faktur LIKE ? OR c.nama_customer LIKE ? " +
                     "ORDER BY p.id_jual DESC";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Penjualan> filterByDate(String dari, String sampai) {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, c.nama_customer, u.nama_lengkap AS nama_user, " +
                     "(SELECT COUNT(*) FROM tb_detail_penjualan d WHERE d.id_jual = p.id_jual) AS jumlah_item " +
                     "FROM tb_penjualan p " +
                     "JOIN tb_customer c ON p.id_customer = c.id_customer " +
                     "JOIN tb_user u ON p.id_user = u.id_user " +
                     "WHERE p.tgl_transaksi BETWEEN ? AND ? " +
                     "ORDER BY p.id_jual DESC";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dari);
            ps.setString(2, sampai);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public String generateNoFaktur() {
        java.time.LocalDate today = java.time.LocalDate.now();
        String dateStr = today.format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        String prefix = "INV-" + dateStr + "-";

        String sql = "SELECT no_faktur FROM tb_penjualan WHERE no_faktur LIKE ? ORDER BY no_faktur DESC LIMIT 1";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, prefix + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String lastId = rs.getString("no_faktur");
                if (lastId != null) {
                    int dashIndex = lastId.lastIndexOf("-");
                    if (dashIndex != -1 && dashIndex < lastId.length() - 1) {
                        try {
                            String numStr = lastId.substring(dashIndex + 1).replaceAll("[^0-9]", "");
                            if (!numStr.isEmpty()) {
                                int num = Integer.parseInt(numStr) + 1;
                                return prefix + String.format("%03d", num);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return prefix + "001";
    }

    public int getTotalTransaksi() {
        String sql = "SELECT COUNT(*) AS total FROM tb_penjualan";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getTotalPendapatan() {
        String sql = "SELECT COALESCE(SUM(total_bayar), 0) AS total FROM tb_penjualan";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTransaksiHariIniCount() {
        String today = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String sql = "SELECT COUNT(*) AS total FROM tb_penjualan WHERE tgl_transaksi = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, today);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getPendapatanHariIni() {
        String today = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String sql = "SELECT COALESCE(SUM(total_bayar), 0) AS total FROM tb_penjualan WHERE tgl_transaksi = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, today);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("total");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<Penjualan> getTop5TransaksiTerbaru() {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.*, c.nama_customer, u.nama_lengkap AS nama_user, " +
                     "(SELECT COUNT(*) FROM tb_detail_penjualan d WHERE d.id_jual = p.id_jual) AS jumlah_item " +
                     "FROM tb_penjualan p " +
                     "JOIN tb_customer c ON p.id_customer = c.id_customer " +
                     "JOIN tb_user u ON p.id_user = u.id_user " +
                     "ORDER BY p.id_jual DESC LIMIT 5";
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Penjualan getById(int idJual) {
        String sql = "SELECT p.*, c.nama_customer, u.nama_lengkap AS nama_user, " +
                     "(SELECT COUNT(*) FROM tb_detail_penjualan d WHERE d.id_jual = p.id_jual) AS jumlah_item " +
                     "FROM tb_penjualan p " +
                     "JOIN tb_customer c ON p.id_customer = c.id_customer " +
                     "JOIN tb_user u ON p.id_user = u.id_user " +
                     "WHERE p.id_jual = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idJual);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Penjualan mapResultSet(ResultSet rs) throws SQLException {
        Penjualan p = new Penjualan();
        p.setIdJual(rs.getInt("id_jual"));
        p.setNoFaktur(rs.getString("no_faktur"));
        p.setTglTransaksi(rs.getString("tgl_transaksi"));
        p.setIdCustomer(rs.getString("id_customer"));
        p.setTotalBayar(rs.getDouble("total_bayar"));
        p.setIdUser(rs.getInt("id_user"));
        p.setNamaCustomer(rs.getString("nama_customer"));
        p.setNamaUser(rs.getString("nama_user"));
        p.setJumlahItem(rs.getInt("jumlah_item"));
        return p;
    }
}
