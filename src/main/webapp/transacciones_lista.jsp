<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.example.demo.beans.Transaccion" %>
<html>
<head><title>Transacciones</title></head>
<body>
<jsp:include page="partials/navbar.jsp" />
<h2>Mis transacciones</h2>
<% if (session.getAttribute("exito") != null) { %>
<p style="color:green;"><%= session.getAttribute("exito") %></p>
<% session.removeAttribute("exito"); %>
<% } %>
<a href="transacciones?accion=form">Nueva transacción</a>
<table border="1" cellpadding="5">
  <tr><th>ID</th><th>Título</th><th>Monto</th><th>Tipo</th>
    <th>Descripción</th><th>Fecha</th><th>Acción</th></tr>
  <%
    List<Transaccion> lista = (List<Transaccion>) request.getAttribute("listaTransacciones");
    if (lista != null) {
      for (Transaccion t : lista) {
  %>
  <tr>
    <td><%= t.getIdtransacciones() %></td>
    <td><%= t.getTitulo() %></td>
    <td><%= t.getMonto() %></td>
    <td><%= t.getTipo() %></td>
    <td><%= t.getDescripcion() %></td>
    <td><%= t.getFecha() %></td>
    <td><a href="transacciones?accion=borrar&id=<%= t.getIdtransacciones() %>"
           onclick="return confirm('¿Eliminar?')">Borrar</a></td>
  </tr>
  <%      }
  } %>
</table>
</body>
</html>