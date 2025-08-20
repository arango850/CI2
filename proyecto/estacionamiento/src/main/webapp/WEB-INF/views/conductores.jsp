<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.proyecto.estacionamiento.model.Conductor" %>

<!DOCTYPE html>
<html>
<head>
    <title>Conductores</title>
</head>
<body>
    <h1>Lista de Conductores</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Cargo</th>
        </tr>
        <%
            List<Conductor> conductores = (List<Conductor>) request.getAttribute("conductores");
            for (Conductor c : conductores) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getNombre() %></td>
            <td><%= c.getCargo() %></td>
        </tr>
        <% } %>
    </table>
    <a href="index.jsp">Volver</a>
</body>
</html>
