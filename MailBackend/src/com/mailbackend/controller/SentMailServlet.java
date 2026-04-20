package com.mailbackend.controller;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.mailbackend.dto.MailDTO;
import com.mailbackend.model.User;
import com.mailbackend.service.MailService;
public class SentMailServlet extends HttpServlet {
    MailService ms = new MailService();
    protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
    {
         res.setContentType("application/json");

        HttpSession ses = req.getSession(false);
        if (ses == null) {
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            res.getWriter().write("{\"message\":\"Not logged in\"}");
            return;
        }

        User u = (User) ses.getAttribute("user");
        if (u == null) {
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            res.getWriter().write("{\"message\":\"Invalid session\"}");
            return;
        }
        List<MailDTO> list=ms.getSentMail(u.getId());
        String json=new Gson().toJson(list);
        res.getWriter().write(json);

    }
    
}
