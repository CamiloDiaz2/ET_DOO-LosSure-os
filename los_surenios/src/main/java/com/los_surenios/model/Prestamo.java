package com.los_surenios.model;

public class Prestamo {
    private int id;
    private Socio socio;
    private JuegoDeMesa juegoDeMesa;

    public Prestamo(int id, Socio socio, JuegoDeMesa juegoDeMesa)
    {
        this.id = id;
        this.socio = socio;
        this.juegoDeMesa = juegoDeMesa;
    }

    public Prestamo(Socio socio, JuegoDeMesa juegoDeMesa)
    {
        this.socio = socio;
        this.juegoDeMesa = juegoDeMesa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public JuegoDeMesa getJuegoDeMesa() {
        return juegoDeMesa;
    }

    public void setJuegoDeMesa(JuegoDeMesa juegoDeMesa) {
        this.juegoDeMesa = juegoDeMesa;
    }
}
