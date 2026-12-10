package com.los_surenios.controller;

import java.util.ArrayList;

import com.los_surenios.dao.JuegoDAO;
import com.los_surenios.model.JuegoDeMesa;
import com.los_surenios.model.JuegoEstrategia;
import com.los_surenios.model.JuegoFamiliar;
import com.los_surenios.model.JuegoRol;

public class JuegoController {
    private JuegoDAO juegoDao;

    public JuegoController()
    {
        juegoDao = new JuegoDAO();
    }

    public boolean guardarJuego(String tipo, String codigo, String nombre, String editorial, String distribuidora, String descripcion, String tarifaDiariaTxt, String diasPrestamoTxt, String nivelComplejidadTxt, boolean requiereDados, String cantidadJugadoresTxt, String edadMinimaRecomendadaTxt, String cantidadDadosTxt, String cantidadpersonajesTxt)
    {
        if (codigo == null || codigo.isBlank() ||
            nombre == null || nombre.isBlank() ||
            editorial == null || editorial.isBlank() ||
            distribuidora == null || distribuidora.isBlank() ||
            descripcion == null || descripcion.isBlank())
        {
            return false;
        }

        try
        {
            int tarifaDiaria = Integer.parseInt(tarifaDiariaTxt.trim());
            int diasPrestamo = Integer.parseInt(diasPrestamoTxt.trim());

            if (tarifaDiaria < 0 || tarifaDiaria > 10000 ||
                diasPrestamo < 3 || diasPrestamo > 15)
            {
                return false;
            }

            if (tipo.equalsIgnoreCase("FAMILIAR"))
            {
                int cantidadJugadores = Integer.parseInt(cantidadJugadoresTxt);
                int edadMinimaRecomendada = Integer.parseInt(edadMinimaRecomendadaTxt);
                
                if (cantidadJugadores < 2 || cantidadJugadores > 10 || edadMinimaRecomendada < 2 || edadMinimaRecomendada > 16)
                {
                    return false;
                }

                JuegoFamiliar juegoFamiliar = new JuegoFamiliar(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadJugadores, edadMinimaRecomendada);

                return juegoDao.guardar(juegoFamiliar);
            }
            else if (tipo.equalsIgnoreCase("ESTRATEGIA"))
            {
                int nivelComplejidad = Integer.parseInt(nivelComplejidadTxt);
                
                if (nivelComplejidad < 1 || nivelComplejidad > 10) return false;

                JuegoEstrategia juegoEstrategia = new JuegoEstrategia(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, nivelComplejidad, requiereDados);

                return juegoDao.guardar(juegoEstrategia);
            }
            else if (tipo.equalsIgnoreCase("ROL"))
            {
                int cantidadDados = Integer.parseInt(cantidadDadosTxt);
                int cantidadPersonajes = Integer.parseInt(cantidadpersonajesTxt);
                
                if (cantidadDados < 6 || cantidadDados > 12 || cantidadPersonajes < 1 || cantidadPersonajes > 5)
                {
                    return false;
                }

                JuegoRol juegoRol = new JuegoRol(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadDados, cantidadPersonajes);

                return juegoDao.guardar(juegoRol);
            }
            else
            {
                return false;
            }
        }
        catch (NumberFormatException e)
        {
            System.out.println("No se pudo registrar el Plan: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<JuegoDeMesa> obtenerTodos()
    {
        return juegoDao.obtenerTodos();
    }

    public boolean actualizarJuego(int id, String tipo, String codigo, String nombre, String editorial, String distribuidora, String descripcion, String tarifaDiariaTxt, String diasPrestamoTxt, String nivelComplejidadTxt, boolean requiereDados, String cantidadJugadoresTxt, String edadMinimaRecomendadaTxt, String cantidadDadosTxt, String cantidadpersonajesTxt)
    {
        if (codigo == null || codigo.isBlank() ||
            nombre == null || nombre.isBlank() ||
            editorial == null || editorial.isBlank() ||
            distribuidora == null || distribuidora.isBlank() ||
            descripcion == null || descripcion.isBlank())
        {
            return false;
        }

        try
        {
            int tarifaDiaria = Integer.parseInt(tarifaDiariaTxt.trim());
            int diasPrestamo = Integer.parseInt(diasPrestamoTxt.trim());

            if (tarifaDiaria < 0 || tarifaDiaria > 10000 ||
                diasPrestamo < 3 || diasPrestamo > 15)
            {
                return false;
            }

            if (tipo.equalsIgnoreCase("FAMILIAR"))
            {
                int cantidadJugadores = Integer.parseInt(cantidadJugadoresTxt);
                int edadMinimaRecomendada = Integer.parseInt(edadMinimaRecomendadaTxt);
                
                if (cantidadJugadores < 2 || cantidadJugadores > 10 || edadMinimaRecomendada < 2 || edadMinimaRecomendada > 16)
                {
                    return false;
                }

                JuegoFamiliar juegoFamiliar = new JuegoFamiliar(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadJugadores, edadMinimaRecomendada);

                return juegoDao.actualizar(juegoFamiliar);
            }
            else if (tipo.equalsIgnoreCase("ESTRATEGIA"))
            {
                int nivelComplejidad = Integer.parseInt(nivelComplejidadTxt);
                
                if (nivelComplejidad < 1 || nivelComplejidad > 10) return false;

                JuegoEstrategia juegoEstrategia = new JuegoEstrategia(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, nivelComplejidad, requiereDados);

                return juegoDao.actualizar(juegoEstrategia);
            }
            else if (tipo.equalsIgnoreCase("ROL"))
            {
                int cantidadDados = Integer.parseInt(cantidadDadosTxt);
                int cantidadPersonajes = Integer.parseInt(cantidadpersonajesTxt);
                
                if (cantidadDados < 6 || cantidadDados > 12 || cantidadPersonajes < 1 || cantidadPersonajes > 5)
                {
                    return false;
                }

                JuegoRol juegoRol = new JuegoRol(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo, cantidadDados, cantidadPersonajes);

                return juegoDao.actualizar(juegoRol);
            }
            else
            {
                return false;
            }
        }
        catch (NumberFormatException e)
        {
            System.out.println("No se pudo registrar el Plan: " + e.getMessage());
            return false;
        }
    }

    public boolean borrarJuego(int id)
    {
        if (id <= 0) return false;

        return juegoDao.eliminar(id);
    }
}
