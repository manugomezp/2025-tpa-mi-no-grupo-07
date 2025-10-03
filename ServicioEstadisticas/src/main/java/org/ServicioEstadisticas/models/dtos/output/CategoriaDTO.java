package org.ServicioEstadisticas.models.dtos.output;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CategoriaDTO {
    String nombre;

    public CategoriaDTO(String nombre) {
        this.nombre = nombre;
    }


}

