package org.Agregador.models.dtos.input;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class HechoEstaticoDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha_hecho;
    private String created_at;
    private String updated_at;
    private String ruta_fuente;


}
