<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Agregar Vehículo</title>
</head>
<body>
    <h1>Agregar Vehículo</h1>
    <form action="/agregarVehiculo" method="post">
        Placa: <input type="text" name="placa" required><br>
        Marca: <input type="text" name="marca" required><br>
        Modelo: <input type="text" name="modelo" required><br>
        Tipo de Combustible: <input type="text" name="tipoCombustible" required><br>
        Número de Motor: <input type="text" name="numeroMotor" required><br>
        Conductor ID: <input type="text" name="conductorId" required><br>
        <button type="submit">Guardar</button>
    </form>
</body>
</html>
