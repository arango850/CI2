<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Detalles del Conductor</title>
</head>
<body>
    <h1>Detalles del Conductor</h1>
    <p>Nombre: ${conductor.nombre}</p>
    <p>Cargo: ${conductor.cargo}</p>
    <p>Tipo Identificación: ${conductor.tipoIdentificacion}</p>
    <p>Número Identificación: ${conductor.numeroIdentificacion}</p>

    <h2>Vehículos Asociados</h2>
    <ul>
        <c:forEach var="vehiculo" items="${conductor.vehiculos}">
            <li>${vehiculo.marca} - ${vehiculo.modelo} (Placa: ${vehiculo.placa})</li>
        </c:forEach>
    </ul>
    <a href="/conductores">Volver a la lista</a>
</body>
</html>
