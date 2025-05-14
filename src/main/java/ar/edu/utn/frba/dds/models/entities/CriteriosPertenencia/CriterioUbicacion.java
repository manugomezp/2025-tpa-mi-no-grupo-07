package ar.edu.utn.frba.dds.models.entities.CriteriosPertenencia;

import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Ubicacion;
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
