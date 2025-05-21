package __tpa_mi_no_grupo_07.models.dtos.input;



import lombok.Getter;

import java.util.List;

@Getter
public class ColeccionInputDTO {
    //Integer coleccionId;
    String titulo;
    String descripcion;
    List<Integer> hechosId;
    Integer criterioDePertenenciaId;

}
