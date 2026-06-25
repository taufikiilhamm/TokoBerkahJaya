package controller;

import dao.UserDAO;
import model.User;
import java.util.List;

public class UserController {
    private final UserDAO dao;

    public UserController() {
        this.dao = new UserDAO();
    }

    public List<User> getAll() {
        return dao.getAll();
    }

    public boolean insert(User user) {
        return dao.insert(user);
    }

    public boolean update(User user) {
        return dao.update(user);
    }

    public boolean delete(int idUser) {
        return dao.delete(idUser);
    }

    public List<User> search(String keyword) {
        return dao.search(keyword);
    }

    public boolean isUsernameExists(String username) {
        return dao.isUsernameExists(username);
    }
    
    public User getById(int idUser) {
        return dao.getById(idUser);
    }
}
