package org.Agregador.models.entities.CriteriosPertenencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.Ubicacion;

import java.util.List;

@Entity
@Getter
@NoArgsConstructor
@DiscriminatorValue("ubicacion")
public class CriterioUbicacion extends CriterioPertenencia {

  @OneToOne
  private Ubicacion ubicacion;

  @Column(nullable = false)
  private double distanciaMaximaKm;



  public CriterioUbicacion(Ubicacion ubicacion, double distanciaMaximaKm) {
    this.ubicacion = ubicacion;
    this.distanciaMaximaKm = distanciaMaximaKm;
    this.nombreCriterio = "UBICACION";
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream()
            .filter(hecho -> hecho.getUbicacion()
                    .estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm))
            .toList();
  }

  @Override
  public Boolean cumpleCriterio(Hecho hecho) {
    return hecho.getUbicacion()
            .estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm);
  }
}
