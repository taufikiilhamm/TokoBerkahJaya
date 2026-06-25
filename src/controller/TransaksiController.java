package controller;

import app.Koneksi;
import dao.BarangDAO;
import dao.DetailPenjualanDAO;
import dao.PenjualanDAO;
import model.Barang;
import model.DetailPenjualan;
import model.Penjualan;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller untuk Transaksi Penjualan
 * Menggunakan JDBC Transaction (setAutoCommit, commit, rollback)
 */
public class TransaksiController {

    private final PenjualanDAO penjualanDAO = new PenjualanDAO();
    private final DetailPenjualanDAO detailDAO = new DetailPenjualanDAO();
    private final BarangDAO barangDAO = new BarangDAO();

    public String generateNoFaktur() {
        return penjualanDAO.generateNoFaktur();
    }

    /**
     * Simpan transaksi penjualan lengkap dengan JDBC Transaction
     * 1. Insert ke tb_penjualan
     * 2. Insert ke tb_detail_penjualan
     * 3. Update stok barang
     */
    public boolean simpanTransaksi(Penjualan penjualan, List<DetailPenjualan> details) {
        Connection conn = null;
        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            // 1. Insert Penjualan
            int idJual = penjualanDAO.insert(penjualan, conn);
            if (idJual < 0) {
                conn.rollback();
                return false;
            }

            // 2. Insert Detail dan Update Stok
            for (DetailPenjualan detail : details) {
                detail.setIdJual(idJual);
                detailDAO.insert(detail, conn);
                barangDAO.updateStok(detail.getIdBarang(), detail.getJumlahBeli(), conn);
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public Barang getBarangById(String id) {
        return barangDAO.getById(id);
    }
}
