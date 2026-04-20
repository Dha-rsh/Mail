package com.mailbackend.controller;

import jakarta.servlet.http.*;

import java.io.IOException;

import jakarta.servlet.*;

public class CORS implements Filter {
    public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain) throws ServletException,IOException
    {
        System.out.println("CORS FILTER HIT");
        HttpServletResponse resp=(HttpServletResponse) res;
        HttpServletRequest requ=(HttpServletRequest) req;
        resp.setHeader("Access-Control-Allow-Origin","http://localhost:5173");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setHeader("Access-Control-Allow-Methods","POST,GET,PUT,DELETE,OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers","Content-Type");
        if ("OPTIONS".equalsIgnoreCase(requ.getMethod())) {
        resp.setStatus(HttpServletResponse.SC_OK);
        return; 
        }
        chain.doFilter(req,res);
    }
    
}
