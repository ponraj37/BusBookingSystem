<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.busbooking.service.BusService" %>
<%@ page import="com.busbooking.model.Bus" %>
<%@ page import="java.util.List" %>
<%
    String source = request.getParameter("source");
    String destination = request.getParameter("destination");
    
    BusService busService = new BusService();
    List<Bus> buses = busService.searchBuses(source, destination);
%>
<!DOCTYPE html>
<html>
<head>
    <title>Available Buses</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Available Buses from <%= source %> to <%= destination %></h2>
        
        <% if (buses.isEmpty()) { %>
            <p>No buses found for the selected route.</p>
        <% } else { %>
            <table>
                <tr>
                    <th>Bus Number</th>
                    <th>Bus Type</th>
                    <th>Departure</th>
                    <th>Arrival</th>
                    <th>Fare</th>
                    <th>Available Seats</th>
                    <th>Action</th>
                </tr>
                <% for (Bus bus : buses) { %>
                <tr>
                    <td><%= bus.getBusNumber() %></td>
                    <td><%= bus.getBusType() %></td>
                    <td><%= bus.getRoute().getDepartureTime() %></td>
                    <td><%= bus.getRoute().getArrivalTime() %></td>
                    <td>$<%= bus.getRoute().getFare() %></td>
                    <td><%= bus.getAvailableSeats().size() %></td>
                    <td>
                        <a href="booking.jsp?busId=<%= bus.getBusId() %>" class="btn">Book Now</a>
                    </td>
                </tr>
                <% } %>
            </table>
        <% } %>
        
        <a href="index.jsp" class="btn">Back to Search</a>
    </div>
</body>
</html>