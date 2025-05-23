package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
import lombok.Getter;

import java.util.List;
@Getter
public class CriterioUbicacion implements CriterioDePertenencia {

  private Long id;
  private Ubicacion ubicacion;

  private double distanciaMaximaKm;

  public CriterioUbicacion(Ubicacion ubicacion, double distanciaMaximaKm) {
    this.ubicacion = ubicacion;
    this.distanciaMaximaKm = distanciaMaximaKm;
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getUbicacion()
        .estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm)).toList();
  }
}
