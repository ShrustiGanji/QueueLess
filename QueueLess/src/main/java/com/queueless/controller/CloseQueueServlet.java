
package com.queueless.controller;

import java.io.IOException;
import com.queueless.service.QueueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/close-queue")
public class CloseQueueServlet extends HttpServlet {

    private QueueService queueService = new QueueService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int queueId = Integer.parseInt(
                    request.getParameter("queueId"));

            boolean closed = queueService.closeQueue(queueId);

            if (closed) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/admin/dashboard");
            } else {
                response.setContentType("text/html");
                response.getWriter().println(
                    "<h3>Unable to close queue.</h3>");
                response.getWriter().println(
                    "<p>The queue may already be closed, "
                    + "invalid, or have a customer currently called.</p>");
                response.getWriter().println(
                    "<a href='" + request.getContextPath()
                    + "/admin/queue-management'>Go back</a>");
            }

        } catch (NumberFormatException e) {
            response.getWriter().println("Invalid queue ID.");
        }
    }
}