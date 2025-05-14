package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import java.util.List;

public interface CriterioDePertenencia {

  public List<Hecho> cumpleCriterio(List<Hecho> hechos);
}
