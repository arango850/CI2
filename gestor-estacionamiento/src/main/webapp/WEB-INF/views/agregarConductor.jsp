<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Agregar Conductor</title>
</head>
<body>
    <h1>Agregar Conductor</h1>
    <form action="agregar-conductor" method="post">
        <label for="nombre">Nombre:</label>
        <input type="text" id="nombre" name="nombre" required>
        <br>
        <label for="cargo">Cargo:</label>
        <input type="text" id="cargo" name="cargo" required>
        <br>
        <label for="tipoIdentificacion">Tipo de Identificación:</label>
        <select id="tipoIdentificacion" name="tipoIdentificacion" required>
            <option value="DNI">DNI</option>
            <option value="Pasaporte">Pasaporte</option>
            <option value="Licencia de Conducir">Licencia de Conducir</option>
        </select>
        <br>
        <label for="numeroIdentificacion">Número de Identificación:</label>
        <input type="text" id="numeroIdentificacion" name="numeroIdentificacion" required>
        <br>
        <button type="submit">Agregar</button>
    </form>

    <c:if test="${not empty agregado}">
        <c:choose>
            <c:when test="${agregado}">
                <p>✅ El conductor ${nombre} con identificación ${numeroIdentificacion} ha sido agregado correctamente.</p>
            </c:when>
            <c:otherwise>
                <p>❌ No se pudo agregar el conductor. Verifique los datos ingresados.</p>
            </c:otherwise>
        </c:choose>
    </c:if>
</body>
</html>
