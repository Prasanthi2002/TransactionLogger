
package com.batta.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class TransactionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String amount = request.getParameter("amount");
        response.setContentType("text/html");
        response.getWriter().println("Transaction of Rs." + amount + " processed successfully.");
    }
}