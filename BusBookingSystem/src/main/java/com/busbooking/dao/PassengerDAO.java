package com.busbooking.dao;

import com.busbooking.model.Passenger;
import java.sql.*;

public class PassengerDAO {
    
    public int createPassenger(Passenger passenger) {
        String sql = "INSERT INTO passengers (name, age, gender, contact_number, email) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, passenger.getName());
            stmt.setInt(2, passenger.getAge());
            stmt.setString(3, passenger.getGender());
            stmt.setString(4, passenger.getContactNumber());
            stmt.setString(5, passenger.getEmail());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public Passenger getPassengerById(int passengerId) {
        String sql = "SELECT * FROM passengers WHERE passenger_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, passengerId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Passenger(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("contact_number"),
                        rs.getString("email")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
