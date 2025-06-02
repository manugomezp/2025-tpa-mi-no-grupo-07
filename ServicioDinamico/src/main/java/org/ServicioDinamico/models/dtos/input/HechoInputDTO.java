package org.ServicioDinamico.models.dtos.input;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class HechoInputDTO {
    Long Id;
    String titulo;
    String descripcion;
    Long categoriaId;
    double latitud;
    double longitud;
    LocalDateTime fecha;
}

