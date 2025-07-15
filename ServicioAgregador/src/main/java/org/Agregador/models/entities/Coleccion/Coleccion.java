
package org.Agregador.models.entities.Coleccion;

import org.Agregador.models.entities.CriteriosPertenencia.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Setter
@Getter
public class Coleccion {
    private Long id;
    private String handle;
    private List<Hecho> hechos;
    private String titulo;
    private String descripcion;
    private List<Fuente> fuentes;
    /// list de fuentes de las que admite hechos
    private CriterioDePertenencia criterioDePertenencia;
    // tipo consenso TODO

    public Coleccion(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.hechos= new ArrayList<>();
    }
    public Coleccion(String titulo, String descripcion, CriterioDePertenencia criterio) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.criterioDePertenencia = criterio;
        this.hechos= new ArrayList<>();
    }

    public void agregarHechos(List<Hecho> hechos){
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(hechos)
                .stream().filter(hecho -> !hecho.getEliminado() && admiteHecho(this.getTipoFuente(hecho))).toList();
        hechos.addAll(cumplenCriterio.stream().toList());
    }
    public Boolean admiteHecho(TipoFuente tipoFuente){
        return fuentes.contains(tipoFuente);
    }
    public TipoFuente getTipoFuente(Hecho hecho){
        return hecho.getFuente().getTipoFuente();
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

    public String generarHandle(Long id) {
        return String.format("COL%05d", id);  // Ej: COL00001
    }
    public List<Hecho> getHechos() {
        return hechos.stream().filter(hecho -> !hecho.getEliminado()).collect(Collectors.toList());
    }

}
