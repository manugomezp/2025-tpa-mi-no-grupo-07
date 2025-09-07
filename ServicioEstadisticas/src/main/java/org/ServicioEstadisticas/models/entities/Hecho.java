package org.ServicioEstadisticas.models.entities;


public class Hecho {

    String coleccion;
    Provincia provincia;
    String categoria;
    String fechaDelHecho;

    public Hecho(String coleccion, Provincia provincia, String categoria, String fechaDelHecho) {
        this.coleccion = coleccion;
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaDelHecho = fechaDelHecho;
    }
}