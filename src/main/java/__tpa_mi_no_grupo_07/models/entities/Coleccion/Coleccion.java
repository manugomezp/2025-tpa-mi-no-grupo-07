<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Coleccion/Coleccion.java
package ar.edu.utn.frba.dds.models.entities.Coleccion;

import ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import ar.edu.utn.frba.dds.models.entities.Fuentes.Fuente;
========
package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Coleccion.java
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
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
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(this.fuente.importarHechos());
        hechos.addAll(cumplenCriterio);
    }
    public void agregarHecho(Hecho hecho){
        if(!hecho.getEliminado()){
            this.hechos.add(hecho);
        }
    }
    public List<Hecho> filtrado(CriterioDePertenencia criterioDePertenencia){
        List<Hecho> hechosAFiltrar = hechos;
        return criterioDePertenencia.cumpleCriterio(hechosAFiltrar);
    }

}
