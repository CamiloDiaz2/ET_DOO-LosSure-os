package com.los_surenios.model;

public class JuegoFamiliar extends JuegoDeMesa {
    private int cantidadJugadores;
    private int edadMinimaRecomendada;

    public JuegoFamiliar(int id, String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int cantidadJugadores, int edadMinimaRecomendada) {
        super(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.cantidadJugadores = cantidadJugadores;
        this.edadMinimaRecomendada = edadMinimaRecomendada;
    }

    public JuegoFamiliar(String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int cantidadJugadores, int edadMinimaRecomendada) {
        super(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.cantidadJugadores = cantidadJugadores;
        this.edadMinimaRecomendada = edadMinimaRecomendada;
    }
    
    public int getCantidadJugadores() {
        return cantidadJugadores;
    }

    public void setCantidadJugadores(int cantidadJugadores) {
        this.cantidadJugadores = cantidadJugadores;
    }

    public int getEdadMinimaRecomendada() {
        return edadMinimaRecomendada;
    }

    public void setEdadMinimaRecomendada(int edadMinimaRecomendada) {
        this.edadMinimaRecomendada = edadMinimaRecomendada;
    }

    @Override
    public int obtenerCostoTotal() {
        return (getTarifaDiaria() * getDiasPrestamo()) + (cantidadJugadores * 100);
    }

    @Override
    public String getTipo() {
        return "FAMILIAR";
    }
}
