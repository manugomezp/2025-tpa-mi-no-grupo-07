package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Hecho {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private String contenidoMultimedia; //mm como queda esta variable;
    private LocalDate fechaDelHecho;
    private LocalDateTime fechaDeCarga;
    private Fuente fuente;
    private Ubicacion ubicacion;
    private TipoOrigen origen;
    private Boolean eliminado = false;
    private List<Etiqueta> etiqueta;
    private LocalDateTime fechaActualizacion;


    public Hecho(Long id, String titulo, String descripcion, String categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho, LocalDateTime fechaDeCarga,Fuente fuente) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fuente = fuente;
        this.fechaDeCarga = fechaDeCarga;
        this.origen = origen; 
        this.etiqueta = new ArrayList<>();
        this.fechaActualizacion = fechaDeCarga;
    }
    public Hecho(Long id, String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
       // this.fuente = fuente;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen; 
        this.etiqueta = new ArrayList<>();
        this.fuente = fuente;
        this.fechaActualizacion = fechaDeCarga;
    }

    //CONSTRUCTOR PARA TESTS
    /*public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen tipoOrigen, LocalDate fechaDelHecho) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = TipoOrigen.CARGA_DATASET; //No va en el constructor... no puedo
        this.etiqueta = new ArrayList<>();
        this.fuente = null;
    }*/
}
