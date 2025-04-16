package CriteriosPertenencia;

import Coleccion.Hecho;
import java.util.ArrayList;
import java.util.List;

public class CriterioCompuesto implements criterioDePertenencia {

  List<criterioDePertenencia> criterios = new ArrayList<>();

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    //TODO
    return hechos;
  }
}
