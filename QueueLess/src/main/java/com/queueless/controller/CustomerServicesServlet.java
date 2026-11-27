
package com.queueless.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.queueless.model.Service;
import com.queueless.service.ServiceService;
import com.queueless.service.QueueService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/customer/services")
public class CustomerServicesServlet extends HttpServlet {

    private final ServiceService serviceService = new ServiceService();
    private final QueueService queueService = new QueueService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Service> services = serviceService.getActiveServices();

        Map<Integer, Integer> openQueues = new HashMap<>();

        for (Service service : services) {

            int queueId = queueService.getOpenQueueId(
                service.getServiceId()
            );

            openQueues.put(service.getServiceId(), queueId);
        }

        request.setAttribute("services", services);
        request.setAttribute("openQueues", openQueues);

        request.getRequestDispatcher("/customer/services.jsp")
               .forward(request, response);
    }
}
