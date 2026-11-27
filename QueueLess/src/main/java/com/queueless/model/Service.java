package com.queueless.model;

public class Service {

    private int serviceId;
    private String serviceName;
    private String description;
    private String status;

    public Service() {
    }

    public Service(String serviceName, String description, String status) {
        this.serviceName = serviceName;
        this.description = description;
        this.status = status;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}