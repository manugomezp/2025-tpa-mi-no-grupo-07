package org.Agregador.models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionOutputDTO {
    // private String id;
    private List<String> hechos;
    private String titulo;
    private String descripcion;
    private String fuente;
    private String criterioDePertenencia;

}
