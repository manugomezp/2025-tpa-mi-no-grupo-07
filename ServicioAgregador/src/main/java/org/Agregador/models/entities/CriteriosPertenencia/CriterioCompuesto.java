package org.Agregador.models.entities.CriteriosPertenencia;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "criterio_compuesto")
@Getter
public class CriterioCompuesto extends CriterioPertenencia {

 // private Long id;
  private List<CriterioPertenencia> criterios = new ArrayList<>();

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    for (CriterioPertenencia criterio : criterios) {
      hechos = criterio.cumpleCriterio(hechos);
    }
    return hechos;
  }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
      return criterios.stream().allMatch(criterio -> criterio.cumpleCriterio(hecho));
    }

    public void addCriterio(CriterioPertenencia criterio) {
    criterios.add(criterio);
  }
}
