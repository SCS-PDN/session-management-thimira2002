package com.course;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

 protected void doPost(HttpServletRequest request, HttpServletResponse response)
   throws ServletException, IOException {

  String username = request.getParameter("username");
  String password = request.getParameter("password");

  if(username.equals("student1") && password.equals("pass1")){

   HttpSession session = request.getSession();
   session.setAttribute("username", username);

   Cookie cookie = new Cookie("username", username);
   response.addCookie(cookie);

   response.sendRedirect("DashboardServlet");

  }else{
   response.getWriter().println("Invalid Login");
  }
 }
}