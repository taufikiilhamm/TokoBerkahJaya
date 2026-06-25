package controller;

import dao.DetailPenjualanDAO;
import dao.PenjualanDAO;
import model.DetailPenjualan;
import model.Penjualan;
import java.util.List;

/**
 * Controller untuk Laporan Penjualan
 */
public class LaporanController {

    private final PenjualanDAO penjualanDAO = new PenjualanDAO();
    private final DetailPenjualanDAO detailDAO = new DetailPenjualanDAO();

    public List<Penjualan> getAll() {
        return penjualanDAO.getAll();
    }

    public List<Penjualan> search(String keyword) {
        return penjualanDAO.search(keyword);
    }

    public List<Penjualan> filterByDate(String dari, String sampai) {
        return penjualanDAO.filterByDate(dari, sampai);
    }

    public Penjualan getById(int idJual) {
        return penjualanDAO.getById(idJual);
    }

    public List<DetailPenjualan> getDetailByIdJual(int idJual) {
        return detailDAO.getByIdJual(idJual);
    }

    public int getTotalTransaksi() {
        return penjualanDAO.getTotalTransaksi();
    }

    public double getTotalPendapatan() {
        return penjualanDAO.getTotalPendapatan();
    }

    public int getTransaksiHariIni() {
        return penjualanDAO.getTransaksiHariIniCount();
    }

    public double getPendapatanHariIni() {
        return penjualanDAO.getPendapatanHariIni();
    }

    public List<Penjualan> getTop5TransaksiTerbaru() {
        return penjualanDAO.getTop5TransaksiTerbaru();
    }

    public List<Object[]> getTop5ProdukTerlaris() {
        return detailDAO.getTop5ProdukTerlaris();
    }
}
