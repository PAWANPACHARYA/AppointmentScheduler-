package com.appointment;

import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
//
//@WebServlet("/checkDuplicate")
public class CheckDuplicateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String date = request.getParameter("date");
        String time = request.getParameter("time");
        String service = request.getParameter("service");

        Appointment appt = new Appointment();
        appt.setDate(date);
        appt.setTime(time);
        appt.setService(service);

        AppointmentDAO dao = new AppointmentDAO();
        boolean exists = dao.isDuplicate(appt);

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.print(exists ? "duplicate" : "available");
    }
}
