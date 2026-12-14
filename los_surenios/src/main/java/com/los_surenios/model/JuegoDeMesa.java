package com.los_surenios.model;

public abstract class JuegoDeMesa implements CostoPago {
    private int id;
    private String codigo;
    private String nombre;
    private String editorial;
    private String distribuidora;
    private String descripcion;
    private int tarifaDiaria;
    private int diasPrestamo;

    public JuegoDeMesa(int id, String codigo, String nombre, String editorial, String distribuidora, String descripcion,
            int tarifaDiaria, int diasPrestamo) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.editorial = editorial;
        this.distribuidora = distribuidora;
        this.descripcion = descripcion;
        this.tarifaDiaria = tarifaDiaria;
        this.diasPrestamo = diasPrestamo;
    }

    public JuegoDeMesa(String codigo, String nombre, String editorial, String distribuidora, String descripcion, int tarifaDiaria,
            int diasPrestamo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.editorial = editorial;
        this.distribuidora = distribuidora;
        this.descripcion = descripcion;
        this.tarifaDiaria = tarifaDiaria;
        this.diasPrestamo = diasPrestamo;
    }

    public abstract String getTipo();
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getDistribuidora() {
        return distribuidora;
    }

    public void setDistribuidora(String distribuidora) {
        this.distribuidora = distribuidora;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(int tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }
}
