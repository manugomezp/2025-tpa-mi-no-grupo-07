package ar.edu.utn.frba.dds.Coleccion;

import ar.edu.utn.frba.dds.CriteriosPertenencia.CriterioCategoria;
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
    private String categoria;
    private String contenidoMultimedia; //mm como queda esta variable;
    private LocalDate fechaDelHecho;
    private LocalDateTime fechaDeCarga;
    private Ubicacion ubicacion;
    private TipoOrigen origen;
    private Boolean eliminado = false;
    private List<String> etiqueta;


    //ELIMINAR CUANDO ANDEN GETTER Y SETTER
//    public void setEliminado(boolean eliminado) {
//        this.eliminado = eliminado;
//    }


    public Hecho(String titulo, String descripcion, String categoria, Ubicacion ubicacion, TipoOrigen origen, LocalDate fechaDelHecho) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaDelHecho = fechaDelHecho;
        this.fechaDeCarga = LocalDateTime.now();
        this.origen = origen; //No va en el constructor... no puedo
        this.etiqueta = new ArrayList<>();
    }

    public boolean getEliminado() {
        return this.eliminado;
    }


//    public String getTitulo() {
//        return titulo;
//    }
//
//    public String getDescripcion() {
//        return descripcion;
//    }
//
//    public String getCategoria() {
//        return categoria;
//    }
//
//    public String getContenidoMultimedia() {
//        return contenidoMultimedia;
//    }
//
//    public LocalDate getFechaDelHecho() {
//        return fechaDelHecho;
//    }
//
//    public LocalDateTime getFechaDeCarga() {
//        return fechaDeCarga;
//    }
//
//    public Ubicacion getUbicacion() {
//        return ubicacion;
//    }
//
//    public TipoOrigen getOrigen() {
//        return origen;
//    }
//

//    public List<String> getEtiqueta() {
//        return etiqueta;
//    }
//Todos los campos pueden ser utilizados por cualquier visitante como filtro de busqueda

}
