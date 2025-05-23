package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;

import java.util.List;

public interface CriterioDePertenencia {
  public Long getId();
  public List<Hecho> cumpleCriterio(List<Hecho> hechos);

}
