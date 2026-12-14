package com.los_surenios.controller;

import java.util.ArrayList;

import com.los_surenios.dao.SocioDAO;
import com.los_surenios.model.Socio;

public class SocioController {
    private SocioDAO socioDAO;

    public SocioController()
    {
        socioDAO = new SocioDAO();
    }

    public boolean guardarSocio(String rut, String nombre, String apellido, String email, String telefono)
    {
        if (rut == null || rut.isBlank() ||
            nombre == null || nombre.isBlank() ||
            apellido == null || apellido.isBlank() ||
            email == null || email.isBlank() ||
            telefono == null || telefono.isBlank())
        {
            return false;
        }
        
        Socio socioFamiliar = new Socio(rut, nombre, apellido, email, telefono);

        return socioDAO.guardar(socioFamiliar);
    }

    public ArrayList<Socio> obtenerTodos()
    {
        return socioDAO.obtenerTodos();
    }

    public boolean actualizarSocio(int id, String rut, String nombre, String apellido, String email, String telefono)
    {
        if (rut == null || rut.isBlank() ||
            nombre == null || nombre.isBlank() ||
            apellido == null || apellido.isBlank() ||
            email == null || email.isBlank() ||
            telefono == null || telefono.isBlank())
        {
            return false;
        }

        Socio socioFamiliar = new Socio(id, rut, nombre, apellido, email, telefono);

        return socioDAO.guardar(socioFamiliar);
    }

    public boolean borrarSocio(int id)
    {
        if (id <= 0) return false;

        return socioDAO.eliminar(id);
    }
}
