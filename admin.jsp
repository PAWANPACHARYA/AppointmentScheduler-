<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<%
    // Check if the admin is logged in
 
    if (session == null || session.getAttribute("admin") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<%@ page import="java.util.List" %>
<%@ page import="com.appointment.Appointment" %>
<%@ page import="com.appointment.AppointmentDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - All Appointments</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        h2 {
            color: #333;
        }
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }
        th, td {
            padding: 10px;
            border: 1px solid #999;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }
        a.back, a.logout {
            display: inline-block;
            margin-top: 15px;
            margin-right: 10px;
            padding: 8px 15px;
            background-color: #007BFF;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        a.back:hover, a.logout:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<h2>All Scheduled Appointments</h2>
<%
    String error = request.getParameter("error");
    if ("too_many_bookings".equals(error)) {
%>
    <p style="color:red;">You've already booked 2 slots for this service today.</p>
<%
    }
%>


<%
    AppointmentDAO dao = new AppointmentDAO();
    List<Appointment> appointments = dao.getAllAppointments();

    if (appointments.isEmpty()) {
%>
    <p>No appointments found.</p>
<%
    } else {
%>
    <table>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Date</th>
            <th>Time</th>
            <th>Service</th>
        </tr>
        <%
            for (Appointment appt : appointments) {
        %>
        <tr>
            <td><%= appt.getName() %></td>
            <td><%= appt.getEmail() %></td>
            <td><%= appt.getPhone() %></td>
            <td><%= appt.getDate() %></td>
            <td><%= appt.getTime() %></td>
            <td><%= appt.getService() %></td>
        </tr>
        <%
            }
        %>
    </table>
<%
    }
%>

<a class="back" href="index.html">← Back to Home</a>
<a class="logout" href="logout">Logout</a>

</body>
</html>
