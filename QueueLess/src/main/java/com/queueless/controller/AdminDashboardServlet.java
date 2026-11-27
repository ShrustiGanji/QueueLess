package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.DashboardStats;
import com.queueless.service.DashboardService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private DashboardService dashboardService = new DashboardService();

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        DashboardStats stats =
                dashboardService.getDashboardStats();

        request.setAttribute("stats", stats);

        request.getRequestDispatcher("/admin/dashboard.jsp")
               .forward(request, response);
    }
}