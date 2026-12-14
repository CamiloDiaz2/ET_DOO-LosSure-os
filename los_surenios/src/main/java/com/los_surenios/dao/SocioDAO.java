package com.los_surenios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.los_surenios.database.ConexionDB;
import com.los_surenios.model.Socio;
    
public class SocioDAO {
    public boolean guardar(Socio socio){
        String sql = "INSERT INTO socios(rut, nombre, apellido, email, telefono" + "VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

                ps.setString(1, socio.getRut());
                ps.setString(2, socio.getNombre());
                ps.setString(3, socio.getApellido());
                ps.setString(4, socio.getEmail());
                ps.setString(5, socio.getTelefono());

                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al guardar " + e.getMessage());
            return false;
        }
    }
    
    public ArrayList<Socio> obtenerTodos() {
        ArrayList<Socio> listaSocios = new ArrayList<>();
        String sql = "SELECT * socios ORDER BY id";

        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String rut = rs.getString("rut");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellido");
                    String email = rs.getString("email");
                    String telefono = rs.getString("telefono");

                    listaSocios.add(new Socio(id, rut, nombre, apellido, email, telefono));
                }
            
        } catch (SQLException e) {
            System.err.println("Error al listar " + e.getMessage());
        }

        return listaSocios;
    }

    public boolean actualizar(Socio socio) {
        String sql = "UPDATE socios SET rut= ?, nombre= ?, apellido= ?, email= ?, telefono= ?, " + "WHERE id= ?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, socio.getRut());
                ps.setString(2, socio.getNombre());
                ps.setString(3, socio.getApellido());
                ps.setString(4, socio.getEmail());
                ps.setString(5, socio.getTelefono());

                ps.setInt(6, socio.getId());
                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM socios WHERE id = ?";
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
