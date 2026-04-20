package com.mailbackend.controller;

import java.io.*;
import com.mailbackend.service.MailService;
import com.mailbackend.dto.AddMail;
import com.mailbackend.model.Mail;
import com.mailbackend.model.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import com.google.gson.Gson;

public class AddMailServlet extends HttpServlet {

    MailService ms = new MailService();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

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

   
        BufferedReader br=req.getReader();
        StringBuilder sb=new StringBuilder();
        String line;
        while((line=br.readLine())!=null)
        {
            sb.append(line);
        }
        String json=sb.toString();

        AddMail m = new Gson().fromJson(json, AddMail.class);

        m.setSender(u.getId());

      
        if (m.getReceiver() ==null|| m.getSubject() == null || m.getMsg() == null) {
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            res.getWriter().write("{\"message\":\"Invalid data\"}");
            return;
        }

        int recId=ms.getRec(m.getReceiver());
        System.out.println(recId);
        if (recId ==-1) {
    res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
    res.getWriter().write("{\"message\":\"Receiver not found\"}");
    return;
}
        Mail ma=new Mail(u.getId(),recId,m.getSubject(),m.getMsg(),false);
        boolean success = ms.addMail(ma);

        if (success) {
            res.setStatus(HttpServletResponse.SC_OK);
            res.getWriter().write("{\"message\":\"Mail sent successfully\"}");
        } else {
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            res.getWriter().write("{\"message\":\"Failed to send mail\"}");
        }
    }
}