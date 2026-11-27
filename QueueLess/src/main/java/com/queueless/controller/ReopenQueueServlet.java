
package com.queueless.controller;

import java.io.IOException;

import com.queueless.service.QueueService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin/reopen-queue")
public class ReopenQueueServlet extends HttpServlet {

    private final QueueService queueService = new QueueService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        try {
            int queueId = Integer.parseInt(
                request.getParameter("queueId")
            );

            boolean reopened = queueService.reopenQueue(queueId);

            if (session != null) {
                session.setAttribute(
                    "message",
                    reopened
                        ? "Queue reopened successfully."
                        : "Unable to reopen queue. Check its date, status and service."
                );
            }

        } catch (NumberFormatException e) {
            if (session != null) {
                session.setAttribute("message", "Invalid queue ID.");
            }
        }

        response.sendRedirect(
            request.getContextPath() + "/admin/queue-history"
        );
    }
}
