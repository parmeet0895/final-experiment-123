package com.login;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String user = request.getParameter("admin");
        String pass = request.getParameter("Kerniji07");

        if ("admin".equals(user) && "Kerniji07".equals(pass)) {
            out.println("<h2>Welcome, " + user + " ✅</h2>");
        } else {
            out.println("<h3 style='color:red;'>Invalid username or password ❌</h3>");
        }
    }
}
