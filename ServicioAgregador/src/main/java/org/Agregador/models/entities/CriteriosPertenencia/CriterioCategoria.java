package org.Agregador.models.entities.CriteriosPertenencia;


import lombok.Getter;

import java.util.List;
@Getter
public class CriterioCategoria implements CriterioDePertenencia {

  private Long id;
  private Categoria categoria;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream()
            .filter(hecho -> hecho.getCategoria().equals(this.categoria))
            .toList();
  }

}
