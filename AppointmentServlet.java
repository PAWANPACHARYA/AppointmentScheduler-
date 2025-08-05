package com.appointment;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class AppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Read form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String date = request.getParameter("date");
        String time = request.getParameter("time");
        String service = request.getParameter("service");

        // Fill Appointment object
        Appointment appointment = new Appointment();
        appointment.setName(name);
        appointment.setEmail(email);
        appointment.setPhone(phone);
        appointment.setDate(date);
        appointment.setTime(time);
        appointment.setService(service);

        // Use DAO
        AppointmentDAO dao = new AppointmentDAO();
        response.setContentType("text/plain"); // Important for fetch()

        // Check duplicate time slot
        if (dao.isDuplicate(appointment)) {
            response.getWriter().write("duplicate");
            return;
        }

        // Check max 2 per day
        if (dao.hasTooManyBookings(appointment)) {
            response.getWriter().write("too_many_bookings");
            return;
        }

        // Save
        boolean saved = dao.save(appointment);
        if (saved) {
            response.getWriter().write("success");
        } else {
            response.getWriter().write("save_failed");
        }
    }
}
