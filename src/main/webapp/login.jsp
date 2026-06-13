<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Iniciar sesión</title></head>
<body>
<h2>Iniciar sesión</h2>
<% if (session.getAttribute("error") != null) { %>
<p style="color:red;"><%= session.getAttribute("error") %></p>
<% session.removeAttribute("error"); %>
<% } %>
<form action="login" method="post">
  <label>Correo:</label><br/>
  <input type="email" name="correo" required/><br/><br/>
  <label>Contraseña:</label><br/>
  <input type="password" name="pass" required/><br/><br/>
  <button type="submit">Ingresar</button>
</form>
</body>
</html>