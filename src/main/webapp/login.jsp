<%-- 
    Document   : login
    Created on : 23-11-2025, 8:31:08 p. m.
    Author     : rodrigo_ortega_morales
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Banco Platinum - Login Ejecutivo</title>
</head>
<body>
    <h1>Login de Ejecutivo</h1>

    <form action="login" method="post">
        <label for="usuario">Usuario:</label>
        <input type="text" id="usuario" name="usuario" required>
        <br><br>

        <label for="password">Contraseña:</label>
        <input type="password" id="password" name="password" required>
        <br><br>

        <button type="submit">Ingresar</button>
    </form>

    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
        <p style="color:red;">Credenciales inválidas (ejemplo referencial sin conexión real a BD).</p>
    <%
        }
    %>

    <p><a href="index.jsp">Volver al inicio</a></p>
</body>
</html>