package org.ServicioDinamico.models.dtos.input;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class CreacionHechoInputDTO {
    
    // ToDo completar cuando este el controller

    private String titulo;
    private String descripcion;
    private Long categoriaId;
    private double latitud;
    private double longitud;
    private List<ContenidoMultimediaDTO> contenidosMultimedia;
    private LocalDateTime fechaDelHecho;
    private List<String> etiquetas;

    private Long idUsuario;

}
