<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Agregar Conductor</title>
</head>
<body>
    <h1>Agregar Conductor</h1>
    <form action="/agregarConductor" method="post">
        Nombre: <input type="text" name="nombre" required><br>
        Cargo: <input type="text" name="cargo" required><br>
        Tipo Identificación: <input type="text" name="tipoIdentificacion" required><br>
        Número Identificación: <input type="text" name="numeroIdentificacion" required><br>
        <button type="submit">Guardar</button>
    </form>
</body>
</html>
