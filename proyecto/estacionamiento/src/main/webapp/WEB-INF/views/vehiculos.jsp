<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.proyecto.estacionamiento.model.Vehiculo" %>

<!DOCTYPE html>
<html>
<head>
    <title>Vehículos</title>
</head>
<body>
    <h1>Lista de Vehículos</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Placa</th>
            <th>Marca</th>
            <th>Modelo</th>
        </tr>
        <%
            List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
            for (Vehiculo v : vehiculos) {
        %>
        <tr>
            <td><%= v.getId() %></td>
            <td><%= v.getPlaca() %></td>
            <td><%= v.getMarca() %></td>
            <td><%= v.getModelo() %></td>
        </tr>
        <% } %>
    </table>
    <a href="index.jsp">Volver</a>
</body>
</html>
