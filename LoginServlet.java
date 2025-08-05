package com.appointment;

import java.io.IOException;
import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

//@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String USERNAME = "pawan";
    private static final String PASSWORD = "1234";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        if (USERNAME.equals(user) && PASSWORD.equals(pass)) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", true);
            response.sendRedirect("admin.jsp");
        } else {
            response.sendRedirect("login.jsp?error=invalid");
        }
    }
}
