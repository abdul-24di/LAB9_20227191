<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Nueva transacción</title></head>
<body>
<jsp:include page="partials/navbar.jsp" />
<h2>Registrar transacción</h2>
<% if (session.getAttribute("error") != null) { %>
<p style="color:red;"><%= session.getAttribute("error") %></p>
<% session.removeAttribute("error"); %>
<% } %>
<form action="transacciones" method="post">
  <label>Título:</label><br/>
  <input type="text" name="titulo" required/><br/><br/>
  <label>Tipo:</label><br/>
  <select name="tipo">
    <option value="ingreso">Ingreso</option>
    <option value="egreso">Egreso</option>
  </select><br/><br/>
  <label>Descripción:</label><br/>
  <textarea name="descripcion"></textarea><br/><br/>
  <label>Monto:</label><br/>
  <input type="number" step="0.01" name="monto" required/><br/><br/>
  <button type="submit">Registrar</button>
</form>
</body>
</html>