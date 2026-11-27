package com.queueless.model;

public class DashboardStats {

    private int totalServices;
    private int activeServices;
    private int openQueues;
    private int customersWaiting;
    private int customersServedToday;
    private int customersCancelledToday;
    private int customersCalled;

    public DashboardStats() {
    }

    public int getTotalServices() {
        return totalServices;
    }

    public void setTotalServices(int totalServices) {
        this.totalServices = totalServices;
    }

    public int getActiveServices() {
        return activeServices;
    }

    public void setActiveServices(int activeServices) {
        this.activeServices = activeServices;
    }

    public int getOpenQueues() {
        return openQueues;
    }

    public void setOpenQueues(int openQueues) {
        this.openQueues = openQueues;
    }

    public int getCustomersWaiting() {
        return customersWaiting;
    }

    public void setCustomersWaiting(int customersWaiting) {
        this.customersWaiting = customersWaiting;
    }

    public int getCustomersServedToday() {
        return customersServedToday;
    }

    public void setCustomersServedToday(int customersServedToday) {
        this.customersServedToday = customersServedToday;
    }

    public int getCustomersCancelledToday() {
        return customersCancelledToday;
    }

    public void setCustomersCancelledToday(int customersCancelledToday) {
        this.customersCancelledToday = customersCancelledToday;
    }
    
    public int getCustomersCalled() {
        return customersCalled;
    }
    
    public void setCustomersCalled(int customersCalled) {
        this.customersCalled = customersCalled;
    }
}