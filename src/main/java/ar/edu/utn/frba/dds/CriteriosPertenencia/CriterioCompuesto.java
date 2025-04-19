package ar.edu.utn.frba.dds.CriteriosPertenencia;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class CriterioCompuesto implements criterioDePertenencia {

  private List<criterioDePertenencia> criterios = new ArrayList<>();

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    for (criterioDePertenencia criterio : criterios) {
      hechos = criterio.cumpleCriterio(hechos);
    }
    return hechos;
  }

  public void addCriterio(criterioDePertenencia criterio) {
    criterios.add(criterio);
  }
}
