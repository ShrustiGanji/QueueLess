
package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.User;
import com.queueless.service.QueueEntryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/customer/cancel-queue")
public class CancelQueueEntryServlet extends HttpServlet {

    private final QueueEntryService queueEntryService =
            new QueueEntryService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        // Assumes your login servlet stores the User object as "user".
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        try {
            int entryId = Integer.parseInt(
                request.getParameter("entryId")
            );

            boolean cancelled = queueEntryService.cancelEntry(
                entryId,
                user.getUserId()
            );

            session.setAttribute(
                "message",
                cancelled
                    ? "Your queue entry was cancelled successfully."
                    : "Unable to cancel this queue entry."
            );

        } catch (NumberFormatException e) {
            session.setAttribute(
                "message",
                "Invalid queue entry ID."
            );
        }

        response.sendRedirect(
            request.getContextPath() + "/customer/queue-status"
        );
    }
}
