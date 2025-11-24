<%-- 
    Document   : horaMedica
    Created on : 23-11-2025, 10:29:19 p. m.
    Author     : panch
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Banco Platinum - Hora Médica Veterinaria</title>
</head>
<body>
    <h1>Registro de Hora Médica Veterinaria</h1>

    <form id="formHora" action="#" method="post">
        <label for="rut">RUT Cliente:</label>
        <input type="text" id="rut" name="rut" required><br><br>

        <label for="mascota">Nombre Mascota:</label>
        <input type="text" id="mascota" name="mascota" required><br><br>

        <label for="fecha">Fecha:</label>
        <input type="date" id="fecha" name="fecha" required><br><br>

        <label for="hora">Hora:</label>
        <input type="time" id="hora" name="hora" required><br><br>

        <button type="submit" id="btnRegistrar">Registrar</button>
    </form>

    <p id="mensaje">
        <!-- Selenium verificará este texto tras el “registro” -->
    </p>

    <script>
        // Lógica referencial simple en el cliente:
        document.getElementById('formHora').addEventListener('submit', function (e) {
            e.preventDefault();
            document.getElementById('mensaje').innerText =
                'Hora médica veterinaria registrada correctamente.';
        });
    </script>

    <p><a href="index.jsp">Volver al inicio</a></p>
</body>
</html>