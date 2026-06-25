package controller;

import dao.KategoriDAO;
import model.Kategori;
import java.util.List;

/**
 * Controller untuk Kategori
 */
public class KategoriController {

    private final KategoriDAO kategoriDAO = new KategoriDAO();

    public List<Kategori> getAll() {
        return kategoriDAO.getAll();
    }

    public Kategori getById(String id) {
        return kategoriDAO.getById(id);
    }

    public boolean insert(Kategori k) {
        return kategoriDAO.insert(k);
    }

    public boolean update(Kategori k) {
        return kategoriDAO.update(k);
    }

    public boolean delete(String id) {
        return kategoriDAO.delete(id);
    }

    public List<Kategori> search(String keyword) {
        return kategoriDAO.search(keyword);
    }

    public boolean isNameExists(String nama) {
        return kategoriDAO.isNameExists(nama);
    }

    public String generateId() {
        return kategoriDAO.generateId();
    }

    public int getTotal() {
        return kategoriDAO.getTotal();
    }
}
