<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Nuevo usuario</title></head>
<body>
<jsp:include page="partials/navbar.jsp" />
<h2>Registrar usuario</h2>
<% if (session.getAttribute("error") != null) { %>
<p style="color:red;"><%= session.getAttribute("error") %></p>
<% session.removeAttribute("error"); %>
<% } %>
<form action="usuarios" method="post">
  <label>Nombre:</label><br/>
  <input type="text" name="nombre" required/><br/><br/>
  <label>Apellido:</label><br/>
  <input type="text" name="apellido" required/><br/><br/>
  <label>DNI:</label><br/>
  <input type="text" name="dni" required/><br/><br/>
  <label>Correo:</label><br/>
  <input type="email" name="correo" required/><br/><br/>
  <label>Contraseña:</label><br/>
  <input type="password" name="pass" required/><br/><br/>
  <button type="submit">Registrar</button>
</form>
</body>
</html>