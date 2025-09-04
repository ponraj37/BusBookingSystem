package com.busbooking.service;

import com.busbooking.dao.BusDAO;
import com.busbooking.model.Bus;
import java.util.List;

public class BusService {
    private BusDAO busDAO;

    public BusService() {
        this.busDAO = new BusDAO();
    }

    public List<Bus> getAllBuses() {
        return busDAO.getAllBuses();
    }

    public Bus getBusById(int busId) {
        return busDAO.getBusById(busId);
    }

    public List<Bus> searchBuses(String source, String destination) {
        return busDAO.searchBuses(source, destination);
    }

    // This method is no longer needed since available seats are loaded with the bus
    // But we can keep it for specific use cases
    public List<Integer> getAvailableSeats(int busId) {
        return busDAO.getAvailableSeats(busId);
    }

    public boolean bookSeats(int busId, int seatNumbers) {
        return busDAO.bookSeat(busId, seatNumbers);
    }
}