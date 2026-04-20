package com.mailbackend.controller;
import jakarta.servlet.http.*;

import java.io.BufferedReader;
import java.io.IOException;

import com.mailbackend.service.UserService;

import jakarta.servlet.*;
import com.google.gson.Gson;
import com.mailbackend.model.User;
public class LoginServlet extends HttpServlet{
    UserService us=new UserService();
    public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
    {
       HttpSession ses=req.getSession();
       if(ses==null)
       {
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
        User u=new Gson().fromJson(json,User.class);
        User u2=us.getUser(u.getEmail());
        if(u.getEmail().equals(u2.getEmail()))
        {
            ses.setAttribute("user",u2);

        }else{
            return;
        }

        
    }
    
}
