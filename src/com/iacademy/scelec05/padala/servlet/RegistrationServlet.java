package com.iacademy.scelec05.padala.servlet;

import com.iacademy.scelec05.padala.domain.Delivery;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegistrationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Servlet 'serves' the entry point thingy in this case the register.jsp
        req.getRequestDispatcher("/WEB-INF/padala-app/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pickUpAddress = req.getParameter("pickUpAddress");
        String dropOffAddress = req.getParameter("dropOffAddress");
        int weight = Integer.parseInt(req.getParameter("weight"));
        int type = 0;

        try {

            // preventive measure to have the weight not negative or zero or something
            if (weight <= 0) {
                type = 1;
                req.getSession().setAttribute("errorType", type);
                resp.sendRedirect(req.getContextPath() + "/error");
                return;
            }

            // if fields are empty
            if (pickUpAddress.trim().isEmpty() || dropOffAddress.trim().isEmpty()) {
                type = 2;
                req.getSession().setAttribute("errorType", type);
                resp.sendRedirect(req.getContextPath() + "/error");
                return;
            }

            // Will use list in Version 2 but so far I am going to use an instantiation directly here since MP6
            // output is 'singular' for the lack of a better term
            Delivery delivery = new Delivery(pickUpAddress, dropOffAddress, weight);
            req.getSession().setAttribute("delivery", delivery);
            resp.sendRedirect(req.getContextPath() + "/success");
        }
        catch(NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format!");
        }

    }
}
