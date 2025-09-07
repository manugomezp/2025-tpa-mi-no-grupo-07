package org.ServicioEstadisticas.models.dtos.input;

import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;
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
    private LocalDateTime fechaDelHecho;
    private LocalDateTime fechaDeCarga;
    private LocalDateTime fechaDeActualizacion;
    private List<ContenidoMultimediaInputDTO> cmDTO;
}