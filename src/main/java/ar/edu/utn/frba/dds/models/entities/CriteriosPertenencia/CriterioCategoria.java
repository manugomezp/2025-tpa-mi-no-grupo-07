package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Categoria;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import java.util.List;

public class CriterioCategoria implements CriterioDePertenencia {

  private Categoria categoria;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getCategoria().equals(this.categoria))
        .toList();
  }

}
