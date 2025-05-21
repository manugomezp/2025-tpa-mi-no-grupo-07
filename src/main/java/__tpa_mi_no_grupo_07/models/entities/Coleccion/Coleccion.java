package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Coleccion {
    private Integer id;
    private String handle;
    private List<Hecho> hechos;
    private List<Integer> hechosId;
    private String titulo;
    private String descripcion;
   // private Fuente fuente;
    private CriterioDePertenencia criterioDePertenencia;

// TODO. El administrador podria crear la coleccion sin haberle asignado hechos?
    public Coleccion(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechos = new ArrayList<>();
      //  this.fuente = fuente;
    }
    public Coleccion(String titulo, String descripcion, List<Integer> hechosId, CriterioDePertenencia criterio) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechosId = new ArrayList<>();
        //  this.fuente = fuente;
    }

    public void agregarHechos(List<Hecho> hechos){
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(hechos);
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
