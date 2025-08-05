package com.appointment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // Check for duplicate appointment
    public boolean isDuplicate(Appointment appointment) {
        boolean isDuplicate = false;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM appointments WHERE date = ? AND time = ? AND service = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, appointment.getDate());
            stmt.setString(2, appointment.getTime());
            stmt.setString(3, appointment.getService());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                isDuplicate = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isDuplicate;
    }
    public boolean hasTooManyBookings(Appointment appt) {
        String sql = "SELECT COUNT(*) FROM appointments WHERE email = ? AND phone = ? AND date = ? AND service = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, appt.getEmail());
            stmt.setString(2, appt.getPhone());
            stmt.setString(3, appt.getDate());
            stmt.setString(4, appt.getService());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count >= 2; // ❌ Already booked 2 or more
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Save new appointment
    public boolean save(Appointment appointment) {
        boolean success = false;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO appointments (name, email, phone, date, time, service) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, appointment.getName());
            stmt.setString(2, appointment.getEmail());
            stmt.setString(3, appointment.getPhone());
            stmt.setString(4, appointment.getDate());
            stmt.setString(5, appointment.getTime());
            stmt.setString(6, appointment.getService());

            int rowsInserted = stmt.executeUpdate();
            success = rowsInserted > 0;
        } catch (Exception e) {
            // 🔴 Add this to get details
            e.printStackTrace();
            System.out.println("DB ERROR: " + e.getMessage());
        }
        return success;
    }

   

    // Get all appointments (used in admin.jsp)
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM appointments ORDER BY date, time";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setName(rs.getString("name"));
                appointment.setEmail(rs.getString("email"));
                appointment.setPhone(rs.getString("phone"));
                appointment.setDate(rs.getString("date"));
                appointment.setTime(rs.getString("time"));
                appointment.setService(rs.getString("service"));

                appointments.add(appointment);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return appointments;
    }
}
