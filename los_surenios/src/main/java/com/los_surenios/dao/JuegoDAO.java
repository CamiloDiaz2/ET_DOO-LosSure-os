package com.los_surenios.dao;

import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import com.los_surenios.database.ConexionDB;
import com.los_surenios.model.JuegoDeMesa;
import com.los_surenios.model.JuegoEstrategia;
import com.los_surenios.model.JuegoFamiliar;
import com.los_surenios.model.JuegoRol;

import oracle.jdbc.driver.parser.SqlEarley;

public class JuegoDAO {
    public boolean guardar(JuegoDeMesa juego){
        String sql = "INSERT INTO juegos_de_mesa(tipo, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, " + "nivelComplejidad, requiereDados, cantidadJugadores, edadMinimaRecomendada, cantidadDados, cantidadPersonajes)" + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

                ps.setString(1, juego.getTipo());
                ps.setString(2, juego.getCodigo());
                ps.setString(3, juego.getNombre());
                ps.setString(4, juego.getEditorial());
                ps.setString(5, juego.getDistribuidora());
                ps.setString(6, juego.getDescripcion());
                ps.setInt(7, juego.getTarifaDiaria());
                ps.setInt(8, juego.getDiasPrestamo());

                if (juego instanceof JuegoEstrategia je) {
                    ps.setInt(9, je.getNivelComplejidad());
                    ps.setString(10, je.isRequiereDados()? "S":"N");
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    
                }else if (juego instanceof JuegoFamiliar jf) {
                    ps.setNull(9, Types.INTEGER);
                    ps.setNull(10, Types.CHAR);
                    ps.setInt(11, jf.getCantidadJugadores());
                    ps.setInt(12, jf.getEdadMinimaRecomendada());
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                }else if (juego instanceof JuegoRol jr) {
                    ps.setNull(9, Types.INTEGER);
                    ps.setNull(10, Types.CHAR);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setInt(13, jr.getCantidadDados());
                    ps.setInt(14, jr.getCantidadpersonajes());
                }
                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al guardar " + e.getMessage());
            return false;
        }
    }
    
    public ArrayList<JuegoDeMesa> obtenerTodos() {
        ArrayList<JuegoDeMesa> listaJuegos = new ArrayList<>();
        String sql = "SELECT * FROM juegosDeMesa ORDER BY id";

        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String tipo = rs.getString("tipo");
                    String codigo = rs.getString("codigo");
                    String nombre = rs.getString("nombre");
                    String editorial = rs.getString("editorial");
                    String distribuidora = rs.getString("distribuidora");
                    String descripcion = rs.getString("descripcion");
                    int tarifaDiaria = rs.getInt("tarifaDiaria");
                    int diasPrestamo = rs.getInt("diasPrestamo");

                    if ("ESTRATEGIA".equalsIgnoreCase(tipo)) {
                        int nivelComplejidad = rs.getInt("nivelComplejidad");
                        boolean requiereDados = "S".equalsIgnoreCase(rs.getString("requiereDados"));
                        listaJuegos.add(new JuegoEstrategia(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, nivelComplejidad, requiereDados));

                    }else if ("FAMILAR".equalsIgnoreCase(tipo)) {
                        int cantidadJugadores = rs.getInt("cantidadJugadores");
                        int edadMinimaRecomendada = rs.getInt("edadMinimaRecomendada");
                        listaJuegos.add(new JuegoFamiliar(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadJugadores, edadMinimaRecomendada));
                        
                    }else if ("ROL".equalsIgnoreCase(tipo)) {
                        int cantidadDados = rs.getInt("cantidadDados");
                        int cantidadPersonajes = rs.getInt("cantidadPersonajes");
                        listaJuegos.add(new JuegoRol(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadDados, cantidadPersonajes));
                        
                    }

                }
            
        } catch (SQLException e) {
            System.err.println("Error al listar " + e.getMessage());
        }

        return listaJuegos;
    }

    public boolean actualizar(JuegoDeMesa juego) {
        String sql = "UPDATE juegosDeMesa SET tipo= ?, codigo= ?, nombre= ?, editorial= ?, distribuidora= ?, descripcion= ?, tarifaDiaria= ?, diasPrestamo= ?, " + "nivelComplejidad= ?, requiereDados= ?, cantidadJugadores= ?, edadMinimaRecomendada= ?, cantidadDados= ?, cantidadPersonajes= ?" + "WHERE id= ?";
        try(Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, juego.getTipo());
                ps.setString(2, juego.getCodigo());
                ps.setString(3, juego.getNombre());
                ps.setString(4, juego.getEditorial());
                ps.setString(5, juego.getDistribuidora());
                ps.setString(6, juego.getDescripcion());
                ps.setInt(7, juego.getTarifaDiaria());
                ps.setInt(8, juego.getDiasPrestamo());

                if (juego instanceof JuegoEstrategia je) {
                    ps.setInt(9, je.getNivelComplejidad());
                    ps.setString(10, je.isRequiereDados()? "S":"N");
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    
                }else if (juego instanceof JuegoFamiliar jf) {
                    ps.setNull(9, Types.INTEGER);
                    ps.setNull(10, Types.CHAR);
                    ps.setInt(11, jf.getCantidadJugadores());
                    ps.setInt(12, jf.getEdadMinimaRecomendada());
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                }else if (juego instanceof JuegoRol jr) {
                    ps.setNull(9, Types.INTEGER);
                    ps.setNull(10, Types.CHAR);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.INTEGER);
                    ps.setInt(13, jr.getCantidadDados());
                    ps.setInt(14, jr.getCantidadpersonajes());
                }
                ps.setInt(15, juego.getId());
                return ps.executeUpdate()>0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM juegosDeMesa WHERE id = ?";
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