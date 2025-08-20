<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Lista de Vehículos</title>
</head>
<body>
    <h1>Vehículos</h1>
    <table border="1">
        <tr>
            <th>Placa</th>
            <th>Marca</th>
            <th>Modelo</th>
            <th>Acciones</th>
        </tr>
        <c:forEach var="vehiculo" items="${vehiculos}">
            <tr>
                <td>${vehiculo.placa}</td>
                <td>${vehiculo.marca}</td>
                <td>${vehiculo.modelo}</td>
                <td>
                    <a href="/vehiculos/${vehiculo.placa}">Ver Detalle</a> |
                    <form action="/vehiculos/${vehiculo.placa}" method="post" style="display:inline;">
                        <input type="hidden" name="_method" value="DELETE">
                        <button type="submit">Eliminar</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
    <a href="/agregarVehiculo">Agregar Vehículo</a>
</body>
</html>
