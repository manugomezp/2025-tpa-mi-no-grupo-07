package __tpa_mi_no_grupo_07.models.dtos.external.proxy;

import java.util.List;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import lombok.Getter;
import lombok.Setter;

public class ProxyResponse {
    @Getter
    @Setter
    List<HechoDTO> hechos;
}
