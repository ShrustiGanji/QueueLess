
package com.queueless.controller;

import java.io.IOException;

import com.queueless.service.QueueService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/cancel-queue")
public class CancelQueueServlet extends HttpServlet {

    private final QueueService queueService = new QueueService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String queueIdParam = request.getParameter("queueId");

        try {
            int queueId = Integer.parseInt(queueIdParam);

            boolean cancelled = queueService.cancelQueue(queueId);

            if (cancelled) {
                request.getSession().setAttribute(
                    "message", "Queue cancelled successfully."
                );
            } else {
                request.getSession().setAttribute(
                    "error", "Unable to cancel queue. Check its current status."
                );
            }

        } catch (NumberFormatException e) {
            request.getSession().setAttribute(
                "error", "Invalid queue ID."
            );
        }

        response.sendRedirect(
            request.getContextPath() + "/admin/queue-management"
        );
    }
}
