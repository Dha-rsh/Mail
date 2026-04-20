package com.mailbackend.controller;
import java.io.IOException;

import com.mailbackend.model.User;
import com.mailbackend.service.UserService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class CheckServlet  extends HttpServlet{
    UserService us=new UserService();
    public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
    {
        String email=req.getParameter("email");
        boolean b=us.checkMail(email);
        res.setContentType("application/json");
        res.getWriter().write("{\"exists\": " + b+ "}");
              
    }
    
}
