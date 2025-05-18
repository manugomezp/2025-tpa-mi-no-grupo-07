<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/CriteriosPertenencia/CriterioCategoria.java
package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Categoria;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
========
package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/CriteriosPertenencia/CriterioCategoria.java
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
