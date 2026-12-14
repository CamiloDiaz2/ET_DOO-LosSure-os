package com.los_surenios.model;

public class JuegoEstrategia extends JuegoDeMesa {
    private int nivelComplejidad;
    private boolean requiereDados;

    public JuegoEstrategia(int id, String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int nivelComplejidad, boolean requiereDados) {
        super(id, codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.nivelComplejidad = nivelComplejidad;
        this.requiereDados = requiereDados;
    }

    public JuegoEstrategia(String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo, int nivelComplejidad, boolean requiereDados) {
        super(codigo, nombre, editorial, distribuidora, descripcion, tarifaDiaria, diasPrestamo);
        this.nivelComplejidad = nivelComplejidad;
        this.requiereDados = requiereDados;
    }

    public int getNivelComplejidad() {
        return nivelComplejidad;
    }

    public void setNivelComplejidad(int nivelComplejidad) {
        this.nivelComplejidad = nivelComplejidad;
    }

    public boolean isRequiereDados() {
        return requiereDados;
    }

    public void setRequiereDados(boolean requiereDados) {
        this.requiereDados = requiereDados;
    }

    @Override
    public int obtenerCostoTotal() {
        return (getTarifaDiaria() * getDiasPrestamo()) + (nivelComplejidad * 500);
    }

    @Override
    public String getTipo() {
        return "ESTRATEGIA";
    }
}
