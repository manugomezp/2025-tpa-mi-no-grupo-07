package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.Coleccion.Categoria;
import ar.edu.utn.frba.dds.Coleccion.Etiqueta;
import ar.edu.utn.frba.dds.Coleccion.TipoOrigen;
import ar.edu.utn.frba.dds.Coleccion.Ubicacion;
import ar.edu.utn.frba.dds.Fuentes.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Hecho {
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private String contenidoMultimedia; //mm como queda esta variable;
    private LocalDate fechaDelHecho;
    private LocalDateTime fechaDeCarga;
    private Ubicacion ubicacion;
    private TipoOrigen origen;
    private Boolean eliminado = false;
    private List<Etiqueta> etiqueta;
    private Fuente fuente;


    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho, Fuente fuente) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen; //No va en el constructor... no puedo
        this.etiqueta = new ArrayList<>();
        this.fuente = fuente;
    }

    //CONSTRUCTOR PARA TESTS
    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen tipoOrigen, LocalDate fechaDelHecho) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = TipoOrigen.CARGA_DATASET; //No va en el constructor... no puedo
        this.etiqueta = new ArrayList<>();
        this.fuente = null;
    }
}
