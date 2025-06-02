package org.ServicioDinamico.models.dtos.output;



import lombok.Data;


@Data
public class HechoOutputDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaDelHecho;
    private String fechaDeCarga;
    private String fechaDeActualizacion;

}
