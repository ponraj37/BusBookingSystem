package com.busbooking.model;

public class Route {
    private int routeId;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private double fare;

    public Route(int routeId, String source, String destination, 
                String departureTime, String arrivalTime, double fare) {
        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.fare = fare;
    }

    // Getters and Setters
    public int getRouteId() { return routeId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public double getFare() { return fare; }
}
