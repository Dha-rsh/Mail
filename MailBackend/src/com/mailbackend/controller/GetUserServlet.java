package com.mailbackend.controller;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.google.gson.Gson;
import com.mailbackend.model.User;

public class GetUserServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
    {
        res.setContentType("application/json");

        HttpSession ses=req.getSession(false);

        if(ses==null)
        {
             res.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
             return;
        }
        User u=(User) ses.getAttribute("user");
        String json=new Gson().toJson(u,User.class);
        res.getWriter().write(json);

    }
}
