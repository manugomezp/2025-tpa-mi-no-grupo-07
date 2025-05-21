package __tpa_mi_no_grupo_07.models.dtos.Coleccion;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class HechoDTO {

    private Integer id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaDelHecho;
    private String fechaDeCarga;
    private String fechaDeActualizacion;

}
