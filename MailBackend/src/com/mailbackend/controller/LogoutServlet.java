package com.mailbackend.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession ses = req.getSession(false);

        if (ses != null) {
            ses.invalidate();
        }

        res.setStatus(HttpServletResponse.SC_OK);
    }
}