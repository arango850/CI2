<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Listado de Vehículos</title>
</head>
<body>
    <h1>Listado de Vehículos</h1>
    <table border="1">
        <tr>
            <th>Placa</th>
            <th>Modelo</th>
            <th>Marca</th>
            <th>Color</th>
        </tr>
        <c:forEach var="vehiculo" items="${vehiculos}">
            <tr>
                <td>${vehiculo.placa}</td>
                <td>${vehiculo.modelo}</td>
                <td>${vehiculo.marca}</td>
                <td>${vehiculo.color}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>