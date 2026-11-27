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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = userService.loginUser(email, password);

        if (user != null) {

            HttpSession session = request.getSession();

            request.changeSessionId();
            
            session.setAttribute("user", user);

            if ("ADMIN".equals(user.getRole())) {

                response.sendRedirect(
                        request.getContextPath() + "/admin/dashboard"
                );

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/customer/dashboard.jsp"
                );
            }
        } else {

            response.getWriter().println("Invalid email or password!");

        }
    }
}