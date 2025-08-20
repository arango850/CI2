<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Eliminar Vehículo</title>
</head>
<body>
    <h1>Eliminar Vehículo</h1>
    <p>¿Estás seguro de que deseas eliminar el vehículo con placa: <strong>${vehiculo.placa}</strong>?</p>
    <form action="/vehiculos/${vehiculo.placa}" method="post">
        <input type="hidden" name="_method" value="DELETE">
        <button type="submit">Sí, eliminar</button>
    </form>
    <a href="/vehiculos">Cancelar</a>
</body>
</html>
