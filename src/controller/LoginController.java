package controller;

import dao.UserDAO;
import model.User;

/**
 * Controller untuk Login
 */
public class LoginController {

    private final UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()) return null;
        if (password == null || password.trim().isEmpty()) return null;
        return userDAO.login(username.trim(), password.trim());
    }
}
