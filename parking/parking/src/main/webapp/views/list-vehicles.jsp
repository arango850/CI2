<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>All Vehicles</title>
</head>
<body>
    <h2>Vehicle List</h2>
    <table border="1">
        <tr>
            <th>License Plate</th>
            <th>Make</th>
            <th>Model</th>
            <th>Driver</th>
        </tr>
        <c:forEach var="vehicle" items="${vehicles}">
            <tr>
                <td>${vehicle.licensePlate}</td>
                <td>${vehicle.make}</td>
                <td>${vehicle.model}</td>
                <td>${vehicle.driver.name}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
