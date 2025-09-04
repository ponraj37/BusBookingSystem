package com.busbooking.model;

import java.util.Date;
import java.util.List;

public class Booking {
    private int bookingId;
    private int busId;
    private int passengerId;
    private Date bookingDate;
    private double totalFare;
    private String status;
    private List<Integer> seats;

    public Booking(int busId, int passengerId, List<Integer> seats, double totalFare) {
        this.busId = busId;
        this.passengerId = passengerId;
        this.seats = seats;
        this.totalFare = totalFare;
        this.bookingDate = new Date();
        this.status = "Confirmed";
    }

    // Getters and Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    
    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }
    
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }
    
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    
    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public List<Integer> getSeats() { return seats; }
    public void setSeats(List<Integer> seats) { this.seats = seats; }
}