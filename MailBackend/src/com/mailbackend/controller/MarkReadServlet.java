package com.mailbackend.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.mailbackend.model.Mail;
import com.mailbackend.service.MailService;

public class MarkReadServlet extends HttpServlet {

    MailService ms = new MailService();

    protected void doPut(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {

    int id = Integer.parseInt(req.getParameter("id"));

    boolean success = ms.markAsRead(id);

    //String json = new Gson().toJson(m);

    if (success) {
        res.setStatus(HttpServletResponse.SC_OK);
    } else {
        res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
    }

    //res.getWriter().write(json);
}
}