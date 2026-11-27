package com.queueless.controller;

import java.io.IOException;

import com.queueless.model.QueueEntry;
import com.queueless.service.QueueEntryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/call-next")
public class CallNextCustomerServlet extends HttpServlet {

    private QueueEntryService queueEntryService =
            new QueueEntryService();

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String queueIdParameter =
                request.getParameter("queueId");

        try {

            int queueId =
                    Integer.parseInt(queueIdParameter);

            QueueEntry entry =
                    queueEntryService.callNextCustomer(queueId);

            if (entry != null) {

                response.getWriter().println(
                    "Customer called successfully!"
                );

                response.getWriter().println(
                    "Token Number: "
                    + entry.getTokenNumber()
                );

            } else {

                response.getWriter().println(
                    "No waiting customers in this queue."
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