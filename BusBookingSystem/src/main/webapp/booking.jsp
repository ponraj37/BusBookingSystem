<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.busbooking.service.BusService" %>
<%@ page import="com.busbooking.model.Bus" %>
<%@ page import="java.util.List" %>
<%
    int busId = Integer.parseInt(request.getParameter("busId"));
    BusService busService = new BusService();
    Bus bus = busService.getBusById(busId);
    
    if (bus == null) {
        response.sendRedirect("index.jsp");
        return;
    }
    
    // Get available seats directly from the bus object
    List<Integer> availableSeats = bus.getAvailableSeats();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Book Bus</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Book Bus: <%= bus.getBusNumber() %></h2>
        <p>Route: <%= bus.getRoute().getSource() %> to <%= bus.getRoute().getDestination() %></p>
        <p>Fare: $<%= bus.getRoute().getFare() %> per seat</p>
        <p>Available Seats: <%= availableSeats.size() %>/<%= bus.getTotalSeats() %></p>
        
        <form action="confirmation.jsp" method="post">
            <input type="hidden" name="busId" value="<%= busId %>">
            
            <h3>Passenger Details</h3>
            <div class="passenger-form">
                <div class="form-group">
                    <label>Name:</label>
                    <input type="text" name="passengerName" required>
                </div>
                <div class="form-group">
                    <label>Age:</label>
                    <input type="number" name="passengerAge" required min="1" max="120">
                </div>
                <div class="form-group">
                    <label>Gender:</label>
                    <select name="passengerGender" required>
                        <option value="">Select Gender</option>
                        <option value="Male">Male</option>
                        <option value="Female">Female</option>
                        <option value="Other">Other</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Contact:</label>
                    <input type="tel" name="passengerContact" required pattern="[0-9]{10}">
                </div>
                <div class="form-group">
                    <label>Email:</label>
                    <input type="email" name="passengerEmail" required>
                </div>
            </div>
            
            <h3>Select Seats (Max 5 seats per booking)</h3>
            <div class="seat-selection">
                <% for (int seat = 1; seat <= bus.getTotalSeats(); seat++) { %>
                    <div class="seat">
                        <input type="checkbox" name="seats" value="<%= seat %>" 
                               <%= availableSeats.contains(seat) ? "" : "disabled" %>
                               onchange="limitSeatSelection()">
                        <label>Seat <%= seat %></label>
                    </div>
                    <% if (seat % 4 == 0) { %><br><% } %>
                <% } %>
            </div>
            
            <button type="submit" class="btn">Confirm Booking</button>
        </form>
        
        <script>
        function limitSeatSelection() {
            var checkboxes = document.querySelectorAll('input[name="seats"]:checked');
            if (checkboxes.length > 5) {
                alert('Maximum 5 seats allowed per booking');
                event.target.checked = false;
            }
        }
        </script>
    </div>
</body>
</html>