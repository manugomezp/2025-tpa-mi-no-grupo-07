package org.ServicioEstadisticas.models.dtos.output;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProvinciaDTO {
    String provincia;

    public ProvinciaDTO(String provincia) {
        this.provincia = provincia;
    }


}

