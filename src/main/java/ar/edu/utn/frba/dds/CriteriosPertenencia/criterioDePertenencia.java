package ar.edu.utn.frba.dds.CriteriosPertenencia;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.List;

public interface criterioDePertenencia {

  public List<Hecho> cumpleCriterio(List<Hecho> hechos);
}
