package CriteriosPertenencia;

import Coleccion.Hecho;
import java.util.Date;
import java.util.List;

public class CriterioFecha implements criterioDePertenencia {

  Date fecha_inicial;
  Date fecha_final;

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    //TODO
    return hechos;
  }
}
