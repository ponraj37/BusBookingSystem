package com.busbooking.model;

import java.util.List;
import java.util.ArrayList;

public class Bus {
    private int busId;
    private String busNumber;
    private String busType;
    private int totalSeats;
    private Route route;
    private List<Integer> availableSeats; // Add this field

    public Bus(int busId, String busNumber, String busType, int totalSeats, Route route) {
        this.busId = busId;
        this.busNumber = busNumber;
        this.busType = busType;
        this.totalSeats = totalSeats;
        this.route = route;
        this.availableSeats = new ArrayList<>(); // Initialize empty list
    }

    // Getters and Setters
    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }
    
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    
    public String getBusType() { return busType; }
    public void setBusType(String busType) { this.busType = busType; }
    
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
    
    // Add getter and setter for availableSeats
    public List<Integer> getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(List<Integer> availableSeats) { this.availableSeats = availableSeats; }
}