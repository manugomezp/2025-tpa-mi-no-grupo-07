package org.ServicioDinamico.models.dtos.input;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class HechoInputDTO {
    
    // ToDo completar cuando este el controller
    Long Id;
    String titulo;
    String descripcion;
    Long categoriaId;
    double latitud;
    double longitud;
    LocalDateTime fecha;
}

