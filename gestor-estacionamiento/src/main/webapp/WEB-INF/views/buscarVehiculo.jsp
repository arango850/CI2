<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Buscar Vehículo</title>
</head>
<body>
    <h1>Buscar Vehículo por Placa</h1>
    <form action="buscar-vehiculo" method="get">
        <label for="placa">Ingrese la placa del vehículo:</label>
        <input type="text" id="placa" name="placa" required>
        <button type="submit">Buscar</button>
    </form>

    <c:if test="${not empty vehiculo}">
        <h2>Resultado:</h2>
        <p><strong>Placa:</strong> ${vehiculo.placa}</p>
        <p><strong>Modelo:</strong> ${vehiculo.modelo}</p>
        <p><strong>Marca:</strong> ${vehiculo.marca}</p>
        <p><strong>Color:</strong> ${vehiculo.color}</p>
    </c:if>
    
    <c:if test="${empty vehiculo}">
        <p>No se encontró un vehículo con esa placa.</p>
    </c:if>
</body>
</html>
