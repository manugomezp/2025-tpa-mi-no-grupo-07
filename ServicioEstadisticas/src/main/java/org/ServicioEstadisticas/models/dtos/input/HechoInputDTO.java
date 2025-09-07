package org.ServicioEstadisticas.models.dtos.input;

import lombok.Data;
import lombok.Getter;

import java.util.List;
@Getter
@Data
public class HechoInputDTO {

    private Long idInterno;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaDelHecho;
    private String fechaDeCarga;
    private String fechaDeActualizacion;
    private List<ContenidoMultimediaInputDTO> cmDTO;
}