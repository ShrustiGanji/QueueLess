
package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.QueueEntry;
import com.queueless.model.QueueJoinResult;
import com.queueless.model.User;
import com.queueless.service.QueueEntryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/customer/join-queue")
public class JoinQueueServlet extends HttpServlet {

    private final QueueEntryService queueEntryService =
            new QueueEntryService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        try {
            int queueId = Integer.parseInt(
                request.getParameter("queueId")
            );

            if (queueId <= 0) {
                throw new NumberFormatException();
            }

            QueueEntry entry = new QueueEntry(
                queueId,
                user.getUserId(),
                0,
                "WAITING"
            );

            QueueJoinResult result =
                    queueEntryService.joinQueue(entry);

            session.setAttribute(
                "queueMessage", result.getMessage()
            );

            session.setAttribute(
                "queueMessageType",
                result.isSuccess() ? "success" : "error"
            );

            if (result.isSuccess()) {
                session.setAttribute(
                    "joinedToken",
                    result.getEntry().getTokenNumber()
                );
            }

            response.sendRedirect(
                request.getContextPath() + "/customer/queue-status"
            );

        } catch (NumberFormatException e) {

            session.setAttribute(
                "queueMessage", "Invalid queue ID."
            );

            session.setAttribute("queueMessageType", "error");

            response.sendRedirect(
                request.getContextPath() + "/customer/services"
            );
        }
    }
}
