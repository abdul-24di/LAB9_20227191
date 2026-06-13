package com.example.demo.servlets;


import com.example.demo.beans.Usuario;
import com.example.demo.dao.UsuarioDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("login");
            return;
        }

        String accion = request.getParameter("accion");
        UsuarioDAO dao = new UsuarioDAO();

        if ("form".equals(accion)) {
            request.getRequestDispatcher("usuarios_form.jsp").forward(request, response);
        } else {
            List<Usuario> lista = dao.listar();
            request.setAttribute("listaUsuarios", lista);
            request.getRequestDispatcher("usuarios_lista.jsp").forward(request, response);
        }
    }

    // creacion de usuarios
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("login");
            return;
        }

        String nombre   = trim(request.getParameter("nombre"));
        String apellido = trim(request.getParameter("apellido"));
        String dni      = trim(request.getParameter("dni"));
        String correo   = trim(request.getParameter("correo"));
        String pass     = request.getParameter("pass");

        UsuarioDAO dao = new UsuarioDAO();
        String error = null;

        if (vacio(nombre) || vacio(apellido) || vacio(dni) || vacio(correo) || vacio(pass)) {
            error = "Todos los campos son requeridos";
        } else if (!dni.matches("\\d{8}")) {
            error = "El DNI debe tener 8 dígitos numéricos";
        } else if (!pass.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,}$")) {
            error = "La contraseña debe tener mínimo 8 caracteres con letras y números";
        } else if (dao.existeDni(dni)) {
            error = "El DNI ya está registrado";
        } else if (dao.existeCorreo(correo)) {
            error = "El correo ya está registrado";
        }

        if (error != null) {
            session.setAttribute("error", error);
            response.sendRedirect("usuarios?accion=form");
            return;
        }

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setDni(dni);
        u.setCorreo(correo);
        u.setPass(pass); // se cifra con SHA2 en el DAO/SQL

        if (dao.crear(u)) {
            session.setAttribute("exito", "Usuario registrado correctamente");
            response.sendRedirect("usuarios");
        } else {
            session.setAttribute("error", "No se pudo registrar el usuario");
            response.sendRedirect("usuarios?accion=form");
        }
    }

    private boolean vacio(String s) { return s == null || s.trim().isEmpty(); }
    private String trim(String s) { return s == null ? null : s.trim(); }
}