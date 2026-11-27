package com.queueless.controller;

import java.io.IOException;
import java.util.List;

import com.queueless.model.Queue;
import com.queueless.model.QueueEntry;
import com.queueless.service.QueueService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/queue-management")
public class QueueManagementServlet extends HttpServlet {

    private QueueService queueService =
            new QueueService();

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        List<Queue> queues =
                queueService.getOpenQueues();

        request.setAttribute("queues", queues);

        // Get currently called customer for each queue
        for (Queue queue : queues) {

            QueueEntry calledEntry =
                    queueService.getCalledEntry(
                            queue.getQueueId()
                    );

            queue.setCalledEntry(calledEntry);
        }

        request.getRequestDispatcher(
                "/admin/queue-management.jsp"
        ).forward(request, response);
    }
}