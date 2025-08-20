<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Detalles del Vehículo</title>
</head>
<body>
    <h1>Detalles del Vehículo</h1>
    <p>Placa: ${vehiculo.placa}</p>
    <p>Marca: ${vehiculo.marca}</p>
    <p>Modelo: ${vehiculo.modelo}</p>
    <p>Tipo de Combustible: ${vehiculo.tipoCombustible}</p>
    <p>Conductor: ${vehiculo.conductor.nombre}</p>

    <a href="/vehiculos">Volver a la lista</a>
</body>
</html>
