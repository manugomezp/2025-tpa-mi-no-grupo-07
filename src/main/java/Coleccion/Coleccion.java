package Coleccion;

import CriteriosPertenencia.criterioDePertenencia;
import Fuentes.Fuente;

import java.util.List;

public class Coleccion {

    List<Hecho> hechos;
    String titulo;
    String descripcion;
    Fuente fuente;
    criterioDePertenencia criterioDePertenencia;

// TODO. El administrador podria crear la coleccion sin haberle asignado hechos?
    public Coleccion(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }


}
