package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.Service;
import com.queueless.service.ServiceService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/create-service")
public class CreateServiceServlet extends HttpServlet {

    private ServiceService serviceService = new ServiceService();

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String serviceName = request.getParameter("serviceName");
        String description = request.getParameter("description");

        Service service = new Service(
                serviceName,
                description,
                "ACTIVE"
        );

        boolean created = serviceService.createService(service);

        if (created) {
            response.sendRedirect(
                request.getContextPath() + "/admin/dashboard.jsp"
            );
        } else {
            response.getWriter().println("Service creation failed!");
        }
    }
}