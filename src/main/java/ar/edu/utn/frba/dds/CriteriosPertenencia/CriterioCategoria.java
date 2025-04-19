package ar.edu.utn.frba.dds.CriteriosPertenencia;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.List;
import java.util.Objects;

public class CriterioCategoria implements criterioDePertenencia {

  private String categoria;

  public CriterioCategoria(String categoria) {
    this.categoria = categoria;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getCategoria().equals(this.categoria))
        .toList();
  }

}
