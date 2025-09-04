package com.busbooking.dao;

import com.busbooking.model.Booking;
import com.busbooking.model.Bus;
import com.busbooking.model.Passenger;
import java.sql.*;
import java.util.*;

public class BookingDAO {
    
    public int createBooking(int busId, int passengerId, List<Integer> seatNumbers, double totalFare) {
        String bookingSql = "INSERT INTO bookings (bus_id, passenger_id, total_fare) VALUES (?, ?, ?)";
        String seatSql = "INSERT INTO booking_seats (booking_id, seat_id) VALUES (?, ?)";
        String updateSeatSql = "UPDATE seats SET is_available = FALSE WHERE seat_id = ?";
        
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Create booking
            int bookingId;
            try (PreparedStatement bookingStmt = conn.prepareStatement(bookingSql, Statement.RETURN_GENERATED_KEYS)) {
                bookingStmt.setInt(1, busId);
                bookingStmt.setInt(2, passengerId);
                bookingStmt.setDouble(3, totalFare);
                
                bookingStmt.executeUpdate();
                try (ResultSet generatedKeys = bookingStmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        bookingId = generatedKeys.getInt(1);
                    } else {
                        throw new SQLException("Creating booking failed, no ID obtained.");
                    }
                }
            }
            
            // Get seat IDs and update availability
            for (int seatNumber : seatNumbers) {
                int seatId = getSeatId(conn, busId, seatNumber);
                
                // Update seat availability
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSeatSql)) {
                    updateStmt.setInt(1, seatId);
                    updateStmt.executeUpdate();
                }
                
                // Link seat to booking
                try (PreparedStatement seatStmt = conn.prepareStatement(seatSql)) {
                    seatStmt.setInt(1, bookingId);
                    seatStmt.setInt(2, seatId);
                    seatStmt.executeUpdate();
                }
            }
            
            conn.commit();
            return bookingId;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return -1;
    }
    
    private int getSeatId(Connection conn, int busId, int seatNumber) throws SQLException {
        String sql = "SELECT seat_id FROM seats WHERE bus_id = ? AND seat_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, busId);
            stmt.setInt(2, seatNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("seat_id");
                }
            }
        }
        throw new SQLException("Seat not found");
    }
    
    public boolean cancelBooking(int bookingId) {
        String updateBookingSql = "UPDATE bookings SET status = 'Cancelled' WHERE booking_id = ?";
        String freeSeatsSql = "UPDATE seats s JOIN booking_seats bs ON s.seat_id = bs.seat_id " +
                             "SET s.is_available = TRUE WHERE bs.booking_id = ?";
        
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Free seats
            try (PreparedStatement seatStmt = conn.prepareStatement(freeSeatsSql)) {
                seatStmt.setInt(1, bookingId);
                seatStmt.executeUpdate();
            }
            
            // Update booking status
            try (PreparedStatement bookingStmt = conn.prepareStatement(updateBookingSql)) {
                bookingStmt.setInt(1, bookingId);
                bookingStmt.executeUpdate();
            }
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }
    
    public Booking getBookingDetails(int bookingId) {
        // Implementation to get complete booking details with joins
        return null;
    }
}