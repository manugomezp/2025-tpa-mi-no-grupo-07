package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import java.util.List;

public class CriterioTitulo implements CriterioDePertenencia {

  private String titulo;

  public CriterioTitulo(String titulo) {
    this.titulo = titulo;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getTitulo().equals(this.titulo)).toList();
  }
}
