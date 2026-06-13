<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.demo.beans.Usuario" %>

<jsp:useBean id="usuarioLogueado" class="com.example.demo.beans.Usuario" scope="session" />
<div style="background:#2c3e50;color:#fff;padding:10px;">
  <strong>Gestión de Gastos &ndash; <%= usuarioLogueado.getNombre() %></strong>
  &nbsp;|&nbsp;
  <a href="usuarios" style="color:#fff;">Usuarios</a>
  &nbsp;|&nbsp;
  <a href="transacciones" style="color:#fff;">Transacciones</a>
  &nbsp;|&nbsp;
  <a href="logout" style="color:#fff;">Cerrar sesión</a>
</div>