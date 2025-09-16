package com.watercan;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class CartServlet extends HttpServlet {
    private List<String> cart = new ArrayList<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String item = req.getParameter("item");
        if(item != null && !item.isEmpty()){
            cart.add(item);
        }
        resp.sendRedirect("cart.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Your Cart Items</h2>");
        for(String item : cart){
            out.println("<p>" + item + "</p>");
        }
    }
}

