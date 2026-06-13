<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.example.demo.beans.Usuario" %>
<html>
<head><title>Usuarios</title></head>
<body>
<jsp:include page="partials/navbar.jsp" />
<h2>Lista de usuarios</h2>
<% if (session.getAttribute("exito") != null) { %>
<p style="color:green;"><%= session.getAttribute("exito") %></p>
<% session.removeAttribute("exito"); %>
<% } %>
<a href="usuarios?accion=form">Nuevo usuario</a>
<table border="1" cellpadding="5">
  <tr><th>ID</th><th>Nombre</th><th>Apellido</th><th>DNI</th><th>Correo</th></tr>
  <%
    List<Usuario> lista = (List<Usuario>) request.getAttribute("listaUsuarios");
    if (lista != null) {
      for (Usuario u : lista) {
  %>
  <tr>
    <td><%= u.getIdusuarios() %></td>
    <td><%= u.getNombre() %></td>
    <td><%= u.getApellido() %></td>
    <td><%= u.getDni() %></td>
    <td><%= u.getCorreo() %></td>
  </tr>
  <%      }
  } %>
</table>
</body>
</html>