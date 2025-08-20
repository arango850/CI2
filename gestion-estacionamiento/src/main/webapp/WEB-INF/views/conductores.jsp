<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Lista de Conductores</title>
</head>
<body>
    <h1>Conductores</h1>
    <table border="1">
        <tr>
            <th>Nombre</th>
            <th>Cargo</th>
            <th>Tipo Identificación</th>
            <th>Número Identificación</th>
            <th>Acciones</th>
        </tr>
        <c:forEach var="conductor" items="${conductores}">
            <tr>
                <td>${conductor.nombre}</td>
                <td>${conductor.cargo}</td>
                <td>${conductor.tipoIdentificacion}</td>
                <td>${conductor.numeroIdentificacion}</td>
                <td>
                    <a href="/conductores/${conductor.id}">Ver Detalle</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <a href="/agregarConductor">Agregar Conductor</a>
</body>
</html>
