package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
@Getter
public class CriterioCompuesto implements CriterioDePertenencia {

  private Long id;
  private List<CriterioDePertenencia> criterios = new ArrayList<>();

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    for (CriterioDePertenencia criterio : criterios) {
      hechos = criterio.cumpleCriterio(hechos);
    }
    return hechos;
  }

  public void addCriterio(CriterioDePertenencia criterio) {
    criterios.add(criterio);
  }
}
