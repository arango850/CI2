<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Eliminar Vehículo</title>
</head>
<body>
    <h1>Eliminar Vehículo</h1>
    <form action="eliminar-vehiculo" method="post">
        <label for="id">Ingrese el ID del vehículo a eliminar:</label>
        <input type="number" id="id" name="id" required>
        <button type="submit">Eliminar</button>
    </form>

    <c:if test="${not empty eliminado}">
        <c:choose>
            <c:when test="${eliminado}">
                <p>✅ El vehículo con ID ${id} ha sido eliminado correctamente.</p>
            </c:when>
            <c:otherwise>
                <p>❌ No se encontró un vehículo con el ID ${id} o el formato del ID no es válido.</p>
            </c:otherwise>
        </c:choose>
    </c:if>
</body>
</html>
