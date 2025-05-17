package __tpa_mi_no_grupo_07.models.dtos.input;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Setter
@Getter
public class HechoInputDTO {
    String titulo;
    String descripcion;
    Long categoriaId;
    double latitud;
    double longitud;
    LocalDate fecha;
}

