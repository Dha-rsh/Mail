package com.mailbackend.controller;
import jakarta.servlet.http.*;

import java.io.BufferedReader;
import java.io.IOException;

import com.mailbackend.service.UserService;

import jakarta.servlet.*;
import com.google.gson.Gson;
import com.mailbackend.model.User;
public class RegisterServlet extends HttpServlet {
    private UserService us=new UserService();
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
    {
        BufferedReader br=req.getReader();
        StringBuilder sb=new StringBuilder();
        String line;
        while((line=br.readLine())!=null)
        {
            sb.append(line);
        }
        String json=sb.toString();
        User u=new Gson().fromJson(json,User.class);
        us.addUser(u);
        
    }
    
}
