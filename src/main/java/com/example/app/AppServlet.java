package com.example.app;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
public class AppServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
         throws ServletException, IOException {
    resp.setContentType("text/html");
    resp.getWriter().println("<h1>Hello from Tomcat!</h1>");
  }
}
