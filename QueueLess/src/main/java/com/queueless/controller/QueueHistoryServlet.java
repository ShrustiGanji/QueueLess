
package com.queueless.controller;

import java.io.IOException;

import com.queueless.service.QueueService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/queue-history")
public class QueueHistoryServlet extends HttpServlet {

    private QueueService queueService = new QueueService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "queues",
                queueService.getAllQueues()
        );

        request.getRequestDispatcher(
                "/admin/queue-history.jsp"
        ).forward(request, response);
    }
}
