<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/CriteriosPertenencia/CriterioFecha.java
package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
========
package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/CriteriosPertenencia/CriterioFecha.java
import java.time.LocalDate;
import java.util.List;

public class CriterioFecha implements CriterioDePertenencia {

  private LocalDate fecha_inicial;
  private LocalDate fecha_final;

  public CriterioFecha(LocalDate fecha_inicial, LocalDate fecha_final) {
    this.fecha_final = fecha_final;
    this.fecha_inicial = fecha_inicial;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getFechaDelHecho().isBefore(fecha_final) &&
        hecho.getFechaDelHecho().isAfter(fecha_inicial)).toList();
  }
}
