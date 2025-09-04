package com.busbooking.dao;

import com.busbooking.model.Bus;
import com.busbooking.model.Route;
import java.sql.*;
import java.util.*;

public class BusDAO {
    
    public List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT b.*, r.* FROM buses b JOIN routes r ON b.route_id = r.route_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Route route = extractRouteFromResultSet(rs);
                Bus bus = extractBusFromResultSet(rs, route);
                buses.add(bus);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buses;
    }
    
    public Bus getBusById(int busId) {
        String sql = "SELECT b.*, r.* FROM buses b JOIN routes r ON b.route_id = r.route_id WHERE b.bus_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, busId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Extract route information
                    Route route = new Route(
                        rs.getInt("route_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getDouble("fare")
                    );
                    
                    // Extract bus information
                    Bus bus = new Bus(
                        rs.getInt("bus_id"),
                        rs.getString("bus_number"),
                        rs.getString("bus_type"),
                        rs.getInt("total_seats"),
                        route
                    );
                    
                    // Load available seats
                    List<Integer> availableSeats = getAvailableSeats(busId);
                    bus.setAvailableSeats(availableSeats);
                    
                    return bus;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving bus with ID: " + busId, e);
        }
        return null;
    }
    
    public List<Bus> searchBuses(String source, String destination) {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT b.*, r.* FROM buses b JOIN routes r ON b.route_id = r.route_id " +
                    "WHERE r.source = ? AND r.destination = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, source);
            stmt.setString(2, destination);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Route route = extractRouteFromResultSet(rs);
                    Bus bus = extractBusFromResultSet(rs, route);
                    buses.add(bus);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buses;
    }
    
    public List<Integer> getAvailableSeats(int busId) {
        List<Integer> availableSeats = new ArrayList<>();
        String sql = "SELECT seat_number FROM seats WHERE bus_id = ? AND is_available = TRUE ORDER BY seat_number";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, busId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    availableSeats.add(rs.getInt("seat_number"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving available seats for bus ID: " + busId, e);
        }
        return availableSeats;
    }
    
    public boolean bookSeat(int busId, int seatNumbers) {
        String sql = "UPDATE seats SET is_available = FALSE WHERE bus_id = ? AND seat_number = ? AND is_available = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, busId);
            stmt.setInt(2, seatNumbers);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean cancelSeat(int busId, int seatNumber) {
        String sql = "UPDATE seats SET is_available = TRUE WHERE bus_id = ? AND seat_number = ? AND is_available = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, busId);
            stmt.setInt(2, seatNumber);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private Route extractRouteFromResultSet(ResultSet rs) throws SQLException {
        return new Route(
            rs.getInt("route_id"),
            rs.getString("source"),
            rs.getString("destination"),
            rs.getString("departure_time"),
            rs.getString("arrival_time"),
            rs.getDouble("fare")
        );
    }
    
    private Bus extractBusFromResultSet(ResultSet rs, Route route) throws SQLException {
        int busId = rs.getInt("bus_id");
        Bus bus = new Bus(
            busId,
            rs.getString("bus_number"),
            rs.getString("bus_type"),
            rs.getInt("total_seats"),
            route
        );
        
        // Load available seats
        List<Integer> availableSeats = getAvailableSeats(busId);
        // Note: This implementation would need adjustment since Bus constructor expects available seats
        return bus;
    }
}