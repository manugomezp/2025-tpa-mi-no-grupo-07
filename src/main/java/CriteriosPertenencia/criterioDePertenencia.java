package CriteriosPertenencia;

import Coleccion.Hecho;
import java.util.List;

public interface criterioDePertenencia {

  public List<Hecho> cumpleCriterio(List<Hecho> hechos);
}
