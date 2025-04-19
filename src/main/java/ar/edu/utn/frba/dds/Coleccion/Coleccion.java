package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.CriteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Setter
@Getter

public class Coleccion {
    private List<Hecho> hechos;
    private String titulo;
    private String descripcion;
    private Fuente fuente;
    private CriterioDePertenencia criterioDePertenencia;

// TODO. El administrador podria crear la coleccion sin haberle asignado hechos?
    public Coleccion(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechos = new ArrayList<>();
    }
    //BORRAR, NO SE XQ NO ME ANDAN LOS GETTERS
    public List<Hecho> getHechos() { return hechos; }///////////

    public void agregarHechos(List<Hecho> listaDeHechos){
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(listaDeHechos);
        hechos.addAll(cumplenCriterio);
    }



}
