package com.example.demo.servlets;

import com.example.demo.beans.Usuario;
import com.example.demo.dao.UsuarioDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@ WebServlet ("/login")

public class LoginServlet extends HttpServlet {

    //formualrio de login
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("usuarioLogueado") != null) {
            response.sendRedirect("usuarios");
            return;
        }
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String correo = request.getParameter("correo");
        String pass   = request.getParameter("pass");

        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = dao.login(correo, pass);

        HttpSession session = request.getSession();
        if (u != null) {
            session.setAttribute("usuarioLogueado", u);
            session.setMaxInactiveInterval(30 * 60); // 30 min
            response.sendRedirect("usuarios");
        } else {
            session.setAttribute("error", "Correo o contraseña incorrectos");
            response.sendRedirect("login");
        }
    }
}


