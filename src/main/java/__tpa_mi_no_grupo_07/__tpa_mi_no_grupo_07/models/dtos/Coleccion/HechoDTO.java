package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.dtos.Coleccion;

import java.util.List;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class HechoDTO {

    private String titulo;
    private String descripcion;
    private String categoria;
    private String contenidoMultimedia; //mm como queda esta variable;
    private String fechaDelHecho;
    private String fechaDeCarga;
    private String ubicacion;
    private String origen;
    private Boolean eliminado = false;
    private List<String> etiqueta;


}
