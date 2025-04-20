package ar.edu.utn.frba.dds.CriteriosPertenencia;

import ar.edu.utn.frba.dds.Coleccion.Hecho;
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
