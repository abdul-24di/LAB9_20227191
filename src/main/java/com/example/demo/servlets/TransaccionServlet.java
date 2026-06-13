package com.example.demo.servlets;



import com.example.demo.beans.Usuario;
import com.example.demo.beans.Transaccion;
import com.example.demo.dao.TransaccionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@ WebServlet ("/transacciones")
public class TransaccionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Usuario logueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (logueado == null) {
            response.sendRedirect("login");
            return;
        }

        String accion = request.getParameter("accion");
        TransaccionDAO dao = new TransaccionDAO();

        if ("form".equals(accion)) {
            request.getRequestDispatcher("transacciones_form.jsp").forward(request, response);
        } else if ("borrar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.borrar(id, logueado.getIdusuarios()); // solo si es suya
            response.sendRedirect("transacciones");
        } else {
            List<Transaccion> lista = dao.listarPorUsuario(logueado.getIdusuarios());
            request.setAttribute("listaTransacciones", lista);
            request.getRequestDispatcher("transacciones_lista.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Usuario logueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (logueado == null) {
            response.sendRedirect("login");
            return;
        }

        String titulo      = trim(request.getParameter("titulo"));
        String tipo        = request.getParameter("tipo");
        String descripcion = request.getParameter("descripcion");
        String montoStr    = request.getParameter("monto");

        String error = null;
        double monto = 0;

        if (vacio(titulo)) {
            error = "El título es requerido";
        } else if (!"ingreso".equals(tipo) && !"egreso".equals(tipo)) {
            error = "El tipo debe ser ingreso o egreso";
        } else {
            try {
                monto = Double.parseDouble(montoStr);
                if (monto <= 0) error = "El monto debe ser mayor a 0";
            } catch (NumberFormatException e) {
                error = "El monto debe ser un número válido";
            }
        }

        if (error != null) {
            session.setAttribute("error", error);
            response.sendRedirect("transacciones?accion=form");
            return;
        }

        Transaccion t = new Transaccion();
        t.setTitulo(titulo);
        t.setTipo(tipo);
        t.setDescripcion(descripcion);
        t.setMonto(monto);
        t.setUsuariosIdusuarios(logueado.getIdusuarios());

        TransaccionDAO dao = new TransaccionDAO();
        if (dao.crear(t)) {
            session.setAttribute("exito", "Transacción registrada");
            response.sendRedirect("transacciones");
        } else {
            session.setAttribute("error", "No se pudo registrar la transacción");
            response.sendRedirect("transacciones?accion=form");
        }
    }

    private boolean vacio(String s) { return s == null || s.trim().isEmpty(); }
    private String trim(String s) { return s == null ? null : s.trim(); }
}
