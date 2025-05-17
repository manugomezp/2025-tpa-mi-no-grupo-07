package __tpa_mi_no_grupo_07.models.dtos.Coleccion;

import java.util.List;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class HechoDTO {

    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaDelHecho;
    private String fechaDeCarga;
    private String fechaDeActualizacion;

}
