package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.QueueEntry;
import com.queueless.model.User;
import com.queueless.service.QueueEntryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/customer/queue-status")
public class QueueStatusServlet extends HttpServlet {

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
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        int userId = user.getUserId();

        QueueEntry entry =
                queueEntryService.getActiveEntryByUser(userId);

        if (entry != null) {

            int position =
                    queueEntryService.getQueuePosition(
                            entry.getQueueId(),
                            entry.getTokenNumber()
                    );

            request.setAttribute("queuePosition", position);
        }

        request.setAttribute("queueEntry", entry);
        
        request.setAttribute(
        	    "queueMessage",
        	    session.getAttribute("queueMessage")
        	);

        	request.setAttribute(
        	    "queueMessageType",
        	    session.getAttribute("queueMessageType")
        	);

        	request.setAttribute(
        	    "joinedToken",
        	    session.getAttribute("joinedToken")
        	);

        	session.removeAttribute("queueMessage");
        	session.removeAttribute("queueMessageType");
        	session.removeAttribute("joinedToken");

        request.getRequestDispatcher(
                "/customer/queue-status.jsp"
        ).forward(request, response);
    }
}