package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.CriteriosPertenencia.criterioDePertenencia;
import Fuentes.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Setter
@Getter
public class Coleccion {
    //BORRAR, NO SE XQ NO ME ANDAN LOS GETTERS
    public List<Hecho> getHechos() {
        return hechos;
    }///////////

    private List<Hecho> hechos;
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private criterioDePertenencia criterioDePertenencia;

// TODO. El administrador podria crear la coleccion sin haberle asignado hechos?
    public Coleccion(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechos = new ArrayList<>();
    }


}
