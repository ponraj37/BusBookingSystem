package com.busbooking.service;

import com.busbooking.dao.BookingDAO;
import com.busbooking.dao.BusDAO;
import com.busbooking.dao.PassengerDAO;
import com.busbooking.model.Bus;
import com.busbooking.model.Passenger;
import java.util.List;

public class BookingService {
    private BookingDAO bookingDAO;
    private BusDAO busDAO;
    private PassengerDAO passengerDAO;

    public BookingService() {
        this.bookingDAO = new BookingDAO();
        this.busDAO = new BusDAO();
        this.passengerDAO = new PassengerDAO();
    }

    public int createBooking(int busId, Passenger passenger, List<Integer> seats) {
        // First create passenger
        int passengerId = passengerDAO.createPassenger(passenger);
        if (passengerId == -1) {
            throw new RuntimeException("Failed to create passenger");
        }

        // Get bus to calculate fare
        Bus bus = busDAO.getBusById(busId);
        if (bus == null) {
            throw new RuntimeException("Bus not found");
        }

        double totalFare = bus.getRoute().getFare() * seats.size();

        // Create booking
        return bookingDAO.createBooking(busId, passengerId, seats, totalFare);
    }

    public boolean cancelBooking(int bookingId) {
        return bookingDAO.cancelBooking(bookingId);
    }
}