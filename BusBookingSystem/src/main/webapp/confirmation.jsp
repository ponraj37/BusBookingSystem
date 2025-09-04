<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.busbooking.model.Bus" %>
<%@ page import="com.busbooking.service.BusService" %>
<%@ page import="com.busbooking.service.BookingService" %>
<%@ page import="com.busbooking.model.Passenger" %>
<%@ page import="java.util.*" %>
<%
    int busId = Integer.parseInt(request.getParameter("busId"));
    String[] seatValues = request.getParameterValues("seats");
    
    if (seatValues == null || seatValues.length == 0) {
        response.sendRedirect("booking.jsp?busId=" + busId + "&error=No seats selected");
        return;
    }
    
    List<Integer> seats = new ArrayList<>();
    for (String seat : seatValues) {
        seats.add(Integer.parseInt(seat));
    }
    
    Passenger passenger = new Passenger(
        request.getParameter("passengerName"),
        Integer.parseInt(request.getParameter("passengerAge")),
        request.getParameter("passengerGender"),
        request.getParameter("passengerContact"),
        request.getParameter("passengerEmail")
    );
    
    BookingService bookingService = new BookingService();
    int bookingId = bookingService.createBooking(busId, passenger, seats);
    
    BusService busService = new BusService();
    Bus bus = busService.getBusById(busId);
%>
<!DOCTYPE html>
<html>
<head>
    <title>Booking Confirmation</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <% if (bookingId != -1) { %>
            <h2>Booking Confirmed!</h2>
            <div class="confirmation-details">
                <h3>Booking Details</h3>
                <p><strong>Booking ID:</strong> <%= bookingId %></p>
                <p><strong>Bus Number:</strong> <%= bus.getBusNumber() %></p>
                <p><strong>Route:</strong> <%= bus.getRoute().getSource() %> to 
                                         <%= bus.getRoute().getDestination() %></p>
                <p><strong>Departure:</strong> <%= bus.getRoute().getDepartureTime() %></p>
                <p><strong>Seats:</strong> <%= String.join(", ", seatValues) %></p>
                <p><strong>Total Fare:</strong> $<%= bus.getRoute().getFare() * seats.size() %></p>
                
                <h3>Passenger Details</h3>
                <p><strong>Name:</strong> <%= passenger.getName() %></p>
                <p><strong>Contact:</strong> <%= passenger.getContactNumber() %></p>
                <p><strong>Email:</strong> <%= passenger.getEmail() %></p>
            </div>
        <% } else { %>
            <h2>Booking Failed!</h2>
            <p>Sorry, there was an error processing your booking. Please try again.</p>
        <% } %>
        
        <a href="index.jsp" class="btn">Book Another Ticket</a>
    </div>
</body>
</html>