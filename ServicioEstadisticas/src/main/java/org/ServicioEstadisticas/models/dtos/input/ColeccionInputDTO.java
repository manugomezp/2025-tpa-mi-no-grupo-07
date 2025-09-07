package org.ServicioEstadisticas.models.dtos.input;

import lombok.Getter;

import java.util.List;

@Getter
public class ColeccionInputDTO {
    private String id;
    private List<HechoInputDTO> hechos;
    private String titulo;
    private String descripcion;
    private String criterioDePertenencia;

}