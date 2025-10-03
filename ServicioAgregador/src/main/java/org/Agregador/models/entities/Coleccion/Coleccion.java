
package org.Agregador.models.entities.Coleccion;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.CriteriosPertenencia.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "coleccion")
public class Coleccion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String handle;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "coleccion_hecho", // Nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "coleccion_id"), // FK hacia Coleccion
            inverseJoinColumns = @JoinColumn(name = "hecho_id") // FK hacia Hecho
    )
    private List<Hecho> hechos;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "descripcion")
    private String descripcion;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "coleccion_fuente",
            joinColumns = @JoinColumn(name = "coleccion_id"),
            inverseJoinColumns = @JoinColumn(name = "fuente_id")
    )
    private List<Fuente> fuentes;

    // Si te pido la colección traeme también su criterio de pertenencia, por eso el EAGER.
    @ManyToOne(fetch = FetchType.EAGER)
    private CriterioPertenencia criterioDePertenencia;

    @Enumerated(EnumType.STRING)
    @Column
    private TipoConsenso tipoConsenso;

    public Coleccion(String titulo, String descripcion, CriterioPertenencia criterio) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.criterioDePertenencia = criterio;
        this.hechos= new ArrayList<>();
        this.fuentes = new ArrayList<>();
        this.tipoConsenso = null;
    }
    public Coleccion(String titulo, String descripcion, CriterioPertenencia criterio, TipoConsenso tipoConsenso) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.criterioDePertenencia = criterio;
        this.hechos= new ArrayList<>();
        this.fuentes = new ArrayList<>();
        this.tipoConsenso = tipoConsenso;
    }

    public void agregarHechos(List<Hecho> hechos){
        List<Hecho> cumplenCriterio = criterioDePertenencia.cumpleCriterio(hechos)
                .stream().filter(hecho -> !hecho.getEliminado() && admiteFuente(hecho.getFuente())).toList();
        this.hechos.addAll(cumplenCriterio.stream().toList());
    }
    public void agregarHecho(Hecho hecho){

        if(criterioDePertenencia.cumpleCriterio(hecho) && admiteFuente(hecho.getFuente()))
            this.hechos.add(hecho);

    }
    public Boolean admiteFuente(Fuente fuente){
        return fuentes.contains(fuente);
    }


    public void agregarHechoTesting(List<Hecho> hecho){
        this.hechos.addAll(hecho);
    }
    public List<Hecho> filtrado(CriterioPertenencia criterioDePertenencia){
        List<Hecho> hechosAFiltrar = hechos;
        return criterioDePertenencia.cumpleCriterio(hechosAFiltrar);
    }

    public void generarHandle(Long id) {
        this.setHandle(String.format("COL%05d", id));   // Ej: COL00001
    }
    public List<Hecho> getHechos() {
        return hechos.stream().filter(hecho -> !hecho.getEliminado()).collect(Collectors.toList());
    }

    public void agregarFuente(Fuente fuente){
        fuentes.add(fuente);
    }
    public void eliminarFuente(Fuente fuente){
        fuentes.remove(fuente);
    }

    public List<Hecho> filtarPorConsenso(){
        return hechos.stream().filter(hecho -> hecho.consensuado(this.tipoConsenso)).toList();
    }

    public List<Hecho> filtarPorConsenso(List<Hecho> hechos){
        return hechos.stream().filter(hecho -> hecho.consensuado(this.tipoConsenso)).toList();
    }

    public void agregarFuentes(List<Fuente> fuentes){
        for(Fuente fuente : fuentes){this.agregarFuente(fuente);}
    }


}
