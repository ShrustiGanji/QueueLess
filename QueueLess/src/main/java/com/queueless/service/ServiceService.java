package com.queueless.service;

import java.util.List;

import com.queueless.dao.ServiceDAO;
import com.queueless.model.Service;

public class ServiceService {

    private ServiceDAO serviceDAO = new ServiceDAO();

    public boolean createService(Service service) {

        if (service.getServiceName() == null ||
            service.getServiceName().isBlank()) {
            return false;
        }

        if (service.getDescription() == null ||
            service.getDescription().isBlank()) {
            return false;
        }

        service.setStatus("ACTIVE");

        return serviceDAO.createService(service);
    }

    public List<Service> getActiveServices() {
        return serviceDAO.getActiveServices();
    }
}