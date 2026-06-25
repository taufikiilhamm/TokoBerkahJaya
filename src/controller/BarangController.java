package controller;

import dao.BarangDAO;
import model.Barang;
import java.util.List;

/**
 * Controller untuk Barang
 */
public class BarangController {

    private final BarangDAO barangDAO = new BarangDAO();

    public List<Barang> getAll() {
        return barangDAO.getAll();
    }

    public Barang getById(String id) {
        return barangDAO.getById(id);
    }

    public boolean insert(Barang b) {
        return barangDAO.insert(b);
    }

    public boolean update(Barang b) {
        return barangDAO.update(b);
    }

    public boolean delete(String id) {
        return barangDAO.delete(id);
    }

    public List<Barang> search(String keyword) {
        return barangDAO.search(keyword);
    }

    public String generateId() {
        return barangDAO.generateId();
    }

    public int getTotal() {
        return barangDAO.getTotal();
    }
}
