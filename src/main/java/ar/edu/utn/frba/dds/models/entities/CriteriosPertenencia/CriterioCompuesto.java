package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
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
