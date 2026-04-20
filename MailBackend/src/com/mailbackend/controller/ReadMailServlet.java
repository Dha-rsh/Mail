package com.mailbackend.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.google.gson.Gson;
import com.mailbackend.model.Mail;
import com.mailbackend.service.MailService;

public class ReadMailServlet extends HttpServlet {

    MailService ms = new MailService();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("application/json");

        int id = Integer.parseInt(req.getParameter("id"));

        Mail m = ms.getMailById(id);

        String json = new Gson().toJson(m);
        res.getWriter().write(json);


    }
}