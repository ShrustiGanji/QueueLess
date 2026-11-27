package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.User;
import com.queueless.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");


        User user = new User(
                name,
                email,
                password,
                "CUSTOMER"
        );

        boolean registered = userService.registerUser(user);


        if (registered) {
        	HttpSession session = request.getSession();

        	session.setAttribute("successMessage",
        	        "Registration successful! Please login with your credentials.");

        	response.sendRedirect(request.getContextPath() + "/login.jsp");
        	return;
        } else {
            response.getWriter().println("Registration failed!");
        }
    }
}