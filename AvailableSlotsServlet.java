package com.appointment;

import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
//import java.text.SimpleDateFormat;

//@WebServlet("/getAvailableSlots")
public class AvailableSlotsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Sample working hours
    private static final String[] ALL_SLOTS = {
        "10:00", "10:30", "11:00", "11:30",
        "12:00", "12:30", "14:00", "14:30",
        "15:00", "15:30", "16:00", "16:30"
    };

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String date = request.getParameter("date");
//        String service= request.getParameter("service"); // Optional, for filtering

        AppointmentDAO dao = new AppointmentDAO();
        List<Appointment> appointments = dao.getAllAppointments();

        Set<String> bookedTimes = new HashSet<>();
        for (Appointment appt : appointments) {
            if (appt.getDate().equals(date)) {
                bookedTimes.add(appt.getTime());
            }
        }

        List<String> available = new ArrayList<>();
        for (String slot : ALL_SLOTS) {
            if (!bookedTimes.contains(slot)) {
                available.add(slot);
            }
        }

        // Return as CSV or JSON
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("[\"" + String.join("\",\"", available) + "\"]");
    }
}
