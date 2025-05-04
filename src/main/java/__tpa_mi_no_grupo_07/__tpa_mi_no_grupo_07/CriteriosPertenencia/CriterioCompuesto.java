package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Coleccion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class CriterioCompuesto implements CriterioDePertenencia {

  private List<CriterioDePertenencia> criterios = new ArrayList<>();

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
