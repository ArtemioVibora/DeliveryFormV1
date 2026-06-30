package com.iacademy.scelec05.padala.servlet;

/*
* Made an error servlet because why not -- here will the user go if they are naughty.
* It's hell!!! Just kidding but anyways -- this satisfies sir's MP6 requirement that if it has
* empty fields it's going to the error JSP.
*
* */

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ErrorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Route to the protected success view layout folder
        req.getRequestDispatcher("/WEB-INF/padala-app/error.jsp").forward(req, resp);
    }
}
