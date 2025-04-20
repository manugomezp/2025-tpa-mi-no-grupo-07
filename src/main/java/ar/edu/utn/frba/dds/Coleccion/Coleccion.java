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
    public Coleccion(String titulo, String descripcion, Fuente fuente) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechos = new ArrayList<>();
        this.fuente = fuente;
    }
    //BORRAR, NO SE XQ NO ME ANDAN LOS GETTERS
    public List<Hecho> getHechos() { return hechos; }///////////
    public void setFuente(Fuente fuente){this.fuente = fuente; }
    public void agregarHechos(){
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(this.fuente.getHechos());
        hechos.addAll(cumplenCriterio);
    }
    public void agregarHecho(Hecho hecho){
        if(!hecho.getEliminado()){
            this.hechos.add(hecho);
        }
    }
    public List<Hecho> Filtrado(CriterioDePertenencia criterioDePertenencia){
        List<Hecho> hechosAFiltrar = hechos;
        return criterioDePertenencia.cumpleCriterio(hechosAFiltrar);
    }

}
