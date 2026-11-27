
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

@WebServlet("/customer/queue-history")
public class CustomerQueueHistoryServlet extends HttpServlet {

    private QueueEntryService queueEntryService =
            new QueueEntryService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("user") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        request.setAttribute(
                "history",
                queueEntryService.getQueueHistoryByUser(
                        user.getUserId()
                )
        );

        request.getRequestDispatcher(
                "/customer/queue-history.jsp"
        ).forward(request, response);
    }
}
