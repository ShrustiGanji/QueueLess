package com.queueless.service;

import com.queueless.dao.DashboardDAO;
import com.queueless.model.DashboardStats;

public class DashboardService {

    private DashboardDAO dashboardDAO = new DashboardDAO();

    public DashboardStats getDashboardStats() {
        return dashboardDAO.getDashboardStats();
    }
}