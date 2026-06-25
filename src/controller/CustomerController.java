package controller;

import dao.CustomerDAO;
import model.Customer;
import java.util.List;

/**
 * Controller untuk Customer
 */
public class CustomerController {

    private final CustomerDAO customerDAO = new CustomerDAO();

    public List<Customer> getAll() {
        return customerDAO.getAll();
    }

    public Customer getById(String id) {
        return customerDAO.getById(id);
    }

    public boolean insert(Customer c) {
        return customerDAO.insert(c);
    }

    public boolean update(Customer c) {
        return customerDAO.update(c);
    }

    public boolean delete(String id) {
        return customerDAO.delete(id);
    }

    public List<Customer> search(String keyword) {
        return customerDAO.search(keyword);
    }

    public String generateId() {
        return customerDAO.generateId();
    }

    public int getTotal() {
        return customerDAO.getTotal();
    }
}
