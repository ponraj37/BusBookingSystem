<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bus Booking System</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Welcome to Bus Booking System</h1>
        <form action="search.jsp" method="get">
            <div class="form-group">
                <label>From:</label>
                <input type="text" name="source" required>
            </div>
            <div class="form-group">
                <label>To:</label>
                <input type="text" name="destination" required>
            </div>
            <div class="form-group">
                <label>Date:</label>
                <input type="date" name="date" required>
            </div>
            <button type="submit">Search Buses</button>
        </form>
    </div>
</body>
</html>