package com.queueless.controller;

import java.io.IOException;

import com.queueless.service.QueueEntryService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/serve-customer")
public class ServeCustomerServlet extends HttpServlet {

    private QueueEntryService queueEntryService =
            new QueueEntryService();

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String entryIdParameter =
                request.getParameter("entryId");

        try {

            int entryId =
                    Integer.parseInt(entryIdParameter);

            boolean served =
                    queueEntryService.serveCustomer(entryId);

            if (served) {

                response.getWriter().println(
                    "Customer served successfully!"
                );

            } else {

                response.getWriter().println(
                    "Unable to serve customer."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "Invalid entry details!"
            );
        }
    }
}