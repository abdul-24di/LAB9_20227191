package com.example.demo.dao;

import com.example.demo.beans.Transaccion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaccionDAO {
    //  se lista por usuario
    public List<Transaccion> listarPorUsuario(int idUsuario) {
        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT idtransacciones, titulo, monto, tipo, descripcion, fecha " +
                "FROM transacciones WHERE usuarios_idusuarios = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaccion t = new Transaccion();
                    t.setIdtransacciones(rs.getInt("idtransacciones"));
                    t.setTitulo(rs.getString("titulo"));
                    t.setMonto(rs.getDouble("monto"));
                    t.setTipo(rs.getString("tipo"));
                    t.setDescripcion(rs.getString("descripcion"));
                    t.setFecha(rs.getString("fecha"));
                    lista.add(t);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public boolean crear(Transaccion t) {
        String sql = "INSERT INTO transacciones " +
                "(monto, descripcion, titulo, fecha, usuarios_idusuarios, tipo) " +
                "VALUES (?, ?, ?, CURDATE(), ?, ?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, t.getMonto());
            ps.setString(2, t.getDescripcion());
            ps.setString(3, t.getTitulo());
            ps.setInt(4, t.getUsuariosIdusuarios());
            ps.setString(5, t.getTipo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }


    public boolean borrar(int idTransaccion, int idUsuario) {
        String sql = "DELETE FROM transacciones " +
                "WHERE idtransacciones = ? AND usuarios_idusuarios = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idTransaccion);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }


}
