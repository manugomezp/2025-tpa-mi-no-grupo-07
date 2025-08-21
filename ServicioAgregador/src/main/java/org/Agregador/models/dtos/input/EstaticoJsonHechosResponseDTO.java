package org.Agregador.models.dtos.input;

import lombok.Data;
import org.Agregador.models.dtos.input.HechoInputDTO;

import java.util.List;

@Data
public class EstaticoJsonHechosResponseDTO {
    private List<HechoEstaticoDTO> hechos;

    public EstaticoJsonHechosResponseDTO(List<HechoEstaticoDTO> hechos) {
        this.hechos = hechos;
    }
}
