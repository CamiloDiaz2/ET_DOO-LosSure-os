package com.los_surenios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.los_surenios.database.ConexionDB;
import com.los_surenios.model.Prestamo;

public class PrestamoDAO {
    public boolean guardar(Prestamo prestamo){
        String sql = "INSERT INTO prestamos(id_socio, id_juego" + "VALUES(?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

                ps.setInt(1, prestamo.getSocio().getId());
                ps.setInt(2, prestamo.getJuegoDeMesa().getId());

                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al guardar " + e.getMessage());
            return false;
        }
    }
    
    public ArrayList<Prestamo> obtenerTodos() {
        ArrayList<Prestamo> listaPrestamos = new ArrayList<>();
        String sql = "SELECT * prestamos ORDER BY id";

        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    int idSocio = rs.getInt("id_socio");
                    int idJuego = rs.getInt("id_juego");

                    //listaPrestamos.add(new Prestamo(id, idSocio, idJuego));
                }
            
        } catch (SQLException e) {
            System.err.println("Error al listar " + e.getMessage());
        }

        return listaPrestamos;
    }

    public boolean actualizar(Prestamo prestamo) {
        String sql = "UPDATE prestamos SET id_socio= ?, id_juego= ?, " + "WHERE id= ?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, prestamo.getSocio().getId());
                ps.setInt(2, prestamo.getJuegoDeMesa().getId());

                ps.setInt(3, prestamo.getId());
                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM prestamos WHERE id = ?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar " + e.getMessage());
            return false;
        }
    }
}
