package org.ServicioFrontEnd.dto.DomainDTO;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoDinamicoDTO {
    private String titulo;
    private String descripcion;
    private Long categoriaId;
    private double latitud;
    private double longitud;
    private List<ContenidoMultimediaDTO> contenidosMultimedia;
    private LocalDateTime fechaDelHecho;
    private Long idUsuario;
}
