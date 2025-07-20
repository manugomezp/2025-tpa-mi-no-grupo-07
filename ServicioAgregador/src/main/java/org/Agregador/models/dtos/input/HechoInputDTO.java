package org.Agregador.models.dtos.input;

import lombok.Getter;
import lombok.Setter;
import org.Agregador.models.dtos.ContenidoMultimediaDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class HechoInputDTO {
    //Long Id;
    // Si cada fuente va a 'instanciar' sus propios hechos, los IDs se pueden repetir.
    // Por ende, sería conveniente que los hechos 'lleguen' al Agregador sin ID y que aquí
    // se le asigne uno de manera tal que no haya IDs repetidos.
    String titulo;
    String descripcion;
    Long categoriaId;
    double latitud;
    double longitud;
    LocalDateTime fechaDelHecho;
    LocalDate fechaDeCarga;
    Boolean procesado;
    String rutaFuente;
    String fuenteId;
    List<ContenidoMultimediaDTO> contenidoMultimedia;


    public HechoInputDTO(String descripcion, String titulo, Long categoriaId, double latitud, double longitud, LocalDateTime fechaDelHecho, Boolean procesado) {
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.categoriaId = categoriaId;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaDelHecho = fechaDelHecho;
        this.procesado = false;
    }
    public HechoInputDTO(String descripcion, String titulo, Long categoriaId, double latitud, double longitud, LocalDateTime fechaDelHecho, Boolean procesado, List<ContenidoMultimediaDTO> contenidoMultimedia ) {
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.categoriaId = categoriaId;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaDelHecho = fechaDelHecho;
        this.procesado = false;
        this.contenidoMultimedia = contenidoMultimedia;
    }

    public HechoInputDTO(String descripcion, String titulo, Long categoriaId, double latitud, double longitud, LocalDateTime fechaDelHecho) {
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.categoriaId = categoriaId;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaDelHecho = fechaDelHecho;
        this.procesado = false;
    }
}

