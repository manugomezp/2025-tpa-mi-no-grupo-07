package org.ServicioDinamico.models.dtos.input;

import lombok.Getter;
import lombok.Setter;
import org.ServicioDinamico.models.entities.Hechos.*;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class HechoInputDTO {
    
    // ToDo completar cuando este el controller
    private Long Id;
    private String titulo;
    private String descripcion;
    private Long categoriaId;
    private double latitud;
    private double longitud;
    private List<ContenidoMultimediaDTO> contenidosMultimedia;
    private LocalDateTime fechaDelHecho;
    private List<String> etiquetas;



}
