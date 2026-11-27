package com.queueless.controller;

import java.io.IOException;


import java.sql.Date;

import com.queueless.model.Queue;
import com.queueless.service.QueueService;
import com.queueless.model.QueueCreateResult;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/create-queue")
public class CreateQueueServlet extends HttpServlet {

    private QueueService queueService = new QueueService();

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String serviceIdParameter = request.getParameter("serviceId");
        String queueDateParameter = request.getParameter("queueDate");

        try {

            int serviceId = Integer.parseInt(serviceIdParameter);
            Date queueDate = Date.valueOf(queueDateParameter);

            Queue queue = new Queue(
                    serviceId,
                    queueDate,
                    "OPEN"
            );

            QueueCreateResult result = queueService.createQueue(queue);

            if (result.isSuccess()) {

                response.sendRedirect(
                        request.getContextPath() + "/admin/dashboard.jsp"
                );

            } else {

                response.getWriter().println(
                        result.getMessage()
                );
            }
        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "Invalid queue details!"
            );
        }
    }
}