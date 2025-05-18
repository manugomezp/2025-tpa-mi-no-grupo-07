<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Coleccion/Hecho.java
package ar.edu.utn.frba.dds.models.entities.Coleccion;

import ar.edu.utn.frba.dds.models.entities.Fuentes.Fuente;
========
package __tpa_mi_no_grupo_07.models.entities.Coleccion;

import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Hecho.java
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
    private Fuente fuente;


<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/Coleccion/Hecho.java
    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho, Fuente fuente) {
========
    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho,Fuente fuente) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fuente = fuente;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen; //No va en el constructor... no puedo
        this.etiqueta = new ArrayList<>();
    }
    public Hecho(String titulo, String descripcion, Categoria categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho) {
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/Coleccion/Hecho.java
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
       // this.fuente = fuente;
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
