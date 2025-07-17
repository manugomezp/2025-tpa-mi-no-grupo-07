package org.Agregador.models.dtos.output;


import lombok.Data;
import org.Agregador.models.dtos.input.HechoInputDTO;

import java.util.List;

@Data
public class DinamicoJsonHechosResponseDTO {
    private List<HechoInputDTO> hechos;

    public DinamicoJsonHechosResponseDTO(List<HechoInputDTO> hechos) {
        this.hechos = hechos;
    }
}
