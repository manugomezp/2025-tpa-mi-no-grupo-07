package org.Agregador.models.dtos.output;

import lombok.Data;

@Data
public class RutaFuenteODTO {
    String ruta;

    public RutaFuenteODTO(String ruta) {
        this.ruta = ruta;
    }
}
