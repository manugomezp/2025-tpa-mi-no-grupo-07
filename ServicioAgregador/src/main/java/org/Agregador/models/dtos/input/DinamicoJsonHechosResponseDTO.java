package org.Agregador.models.dtos.input;


import lombok.Data;

import java.util.List;

@Data
public class DinamicoJsonHechosResponseDTO {
    private List<HechoInputDTO> hechos;
}
