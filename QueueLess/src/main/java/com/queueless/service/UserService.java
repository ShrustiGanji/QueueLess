package com.queueless.service;

import com.queueless.dao.UserDAO;
import com.queueless.util.PasswordUtil;

import com.queueless.model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    public boolean registerUser(User user) {

        if (user.getName() == null || user.getName().isBlank()) {
            return false;
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            return false;
        }

        if (user.getPassword() == null || user.getPassword().length() < 6) {
            return false;
        }

        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        user.setPassword(hashedPassword);

        user.setRole("CUSTOMER");

        return userDAO.registerUser(user);
    }
    
    
    public User loginUser(String email, String password) {

        if (email == null || email.isBlank()) {
            return null;
        }

        if (password == null || password.isBlank()) {
            return null;
        }

        return userDAO.loginUser(email, password);
    }
}