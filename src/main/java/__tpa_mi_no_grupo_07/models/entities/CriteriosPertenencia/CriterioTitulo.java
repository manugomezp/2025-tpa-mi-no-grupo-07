<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/CriteriosPertenencia/CriterioTitulo.java
package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
========
package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/CriteriosPertenencia/CriterioTitulo.java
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
