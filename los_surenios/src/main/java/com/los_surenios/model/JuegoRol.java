package com.los_surenios.model;

public class JuegoRol extends JuegoDeMesa {
    private int cantidadDados;
    private int cantidadpersonajes;

    public JuegoRol(int id, String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int cantidadDados, int cantidadpersonajes) {
        super(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.cantidadDados = cantidadDados;
        this.cantidadpersonajes = cantidadpersonajes;
    }

    public JuegoRol(String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int cantidadDados, int cantidadpersonajes) {
        super(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.cantidadDados = cantidadDados;
        this.cantidadpersonajes = cantidadpersonajes;
    }

    public int getCantidadDados() {
        return cantidadDados;
    }

    public void setCantidadDados(int cantidadDados) {
        this.cantidadDados = cantidadDados;
    }

    public int getCantidadpersonajes() {
        return cantidadpersonajes;
    }

    public void setCantidadpersonajes(int cantidadpersonajes) {
        this.cantidadpersonajes = cantidadpersonajes;
    }

    @Override
    public int obtenerCostoTotal() {
        return (getTarifaDiaria() * getDiasPrestamo()) + (cantidadDados * 250);
    }

    @Override
    public String getTipo() {
        return "ROL";
    }
}
