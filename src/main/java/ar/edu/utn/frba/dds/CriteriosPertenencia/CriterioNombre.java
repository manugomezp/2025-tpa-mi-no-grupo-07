package ar.edu.utn.frba.dds.CriteriosPertenencia;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
import java.util.List;

public class CriterioNombre implements CriterioDePertenencia {

  private String nombre;

  public CriterioNombre(String nombre) {
    this.nombre = nombre;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getTitulo().equals(this.nombre)).toList();
  }
}
