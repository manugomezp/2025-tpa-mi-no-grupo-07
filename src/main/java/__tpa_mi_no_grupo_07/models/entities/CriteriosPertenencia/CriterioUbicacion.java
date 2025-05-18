<<<<<<<< HEAD:src/main/java/ar/edu/utn/frba/dds/models/entities/CriteriosPertenencia/CriterioUbicacion.java
package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Ubicacion;
========
package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
>>>>>>>> 0157e129e480118860777828e7409c5d3b983804:src/main/java/__tpa_mi_no_grupo_07/models/entities/CriteriosPertenencia/CriterioUbicacion.java
import java.util.List;

public class CriterioUbicacion implements CriterioDePertenencia {

  private Ubicacion ubicacion;

  private double distanciaMaximaKm;

  public CriterioUbicacion(Ubicacion ubicacion, double distanciaMaximaKm) {
    this.ubicacion = ubicacion;
    this.distanciaMaximaKm = distanciaMaximaKm;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getUbicacion()
        .estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm)).toList();
  }
}
