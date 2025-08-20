<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Search Vehicle</title>
</head>
<body>
    <h2>Search Vehicle by License Plate</h2>
    <form action="searchVehicle" method="post">
        <label>License Plate:</label>
        <input type="text" name="licensePlate" required>
        <button type="submit">Search</button>
    </form>
</body>
</html>
