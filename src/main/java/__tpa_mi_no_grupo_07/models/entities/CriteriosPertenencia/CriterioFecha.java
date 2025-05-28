package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Getter
public class CriterioFecha implements CriterioDePertenencia {

  private Long id;
  private final LocalDateTime fecha_inicial;
  private final LocalDateTime fecha_final;

  public CriterioFecha(LocalDateTime fecha_inicial, LocalDateTime fecha_final) {
    this.fecha_final = fecha_final;
    this.fecha_inicial = fecha_inicial;
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getFechaDelHecho().isBefore(fecha_final) &&
        hecho.getFechaDelHecho().isAfter(fecha_inicial)).toList();
  }
}
