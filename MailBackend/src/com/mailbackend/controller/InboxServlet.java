package com.mailbackend.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.mailbackend.dto.MailDTO;
import com.mailbackend.model.Mail;
import com.mailbackend.model.User;
import com.mailbackend.service.MailService;

public class InboxServlet extends HttpServlet {

    MailService ms = new MailService();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("application/json");

        HttpSession ses = req.getSession(false);
        if (ses == null) {
            System.out.println("session null");
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        User u = (User) ses.getAttribute("user");
        if (u == null) {
            System.out.println("user null");
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        List<MailDTO> mails = ms.getMailsByUserId(u.getId());

        String json = new Gson().toJson(mails);
        res.getWriter().write(json);
    }
}