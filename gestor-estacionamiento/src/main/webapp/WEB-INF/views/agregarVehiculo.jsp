<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Agregar Vehículo</title>
</head>
<body>
    <h1>Agregar Vehículo</h1>
    <form action="agregar-vehiculo" method="post">
        <label for="placa">Placa:</label>
        <input type="text" id="placa" name="placa" required>
        <br>
        <label for="cilindraje">Cilindraje:</label>
        <input type="number" id="cilindraje" name="cilindraje" required>
        <br>
        <label for="tipoCombustible">Tipo de Combustible:</label>
        <select id="tipoCombustible" name="tipoCombustible" required>
            <option value="Gasolina">Gasolina</option>
            <option value="Diésel">Diésel</option>
            <option value="Eléctrico">Eléctrico</option>
            <option value="Híbrido">Híbrido</option>
        </select>
        <br>
        <label for="numeroMotor">Número de Motor:</label>
        <input type="text" id="numeroMotor" name="numeroMotor" required>
        <br>
        <label for="marca">Marca:</label>
        <input type="text" id="marca" name="marca" required>
        <br>
        <label for="modelo">Modelo (Año):</label>
        <input type="number" id="modelo" name="modelo" required>
        <br>
        <label for="idConductor">ID del Conductor:</label>
        <input type="number" id="idConductor" name="idConductor" required>
        <br>
        <button type="submit">Agregar</button>
    </form>

    <c:if test="${not empty agregado}">
        <c:choose>
            <c:when test="${agregado}">
                <p>✅ El vehículo ${placa} de la marca ${marca} modelo ${modelo} ha sido agregado correctamente.</p>
            </c:when>
            <c:otherwise>
                <p>❌ No se pudo agregar el vehículo. Verifique los datos ingresados.</p>
            </c:otherwise>
        </c:choose>
    </c:if>
</body>
</html>
