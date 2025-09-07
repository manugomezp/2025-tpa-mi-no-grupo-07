package org.Agregador.models.entities.CriteriosPertenencia;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.Ubicacion;

import java.util.List;
@Entity
@Table(name = "criterio_ubicacion")
@Getter
@NoArgsConstructor
public class CriterioUbicacion extends CriterioPertenencia {

  //private Long id;
  @OneToOne
  private Ubicacion ubicacion;
  @Column(nullable = false)
  private double distanciaMaximaKm;

  @Column
  private String nombreCriterio;

  public CriterioUbicacion(Ubicacion ubicacion, double distanciaMaximaKm) {
    this.ubicacion = ubicacion;
    this.distanciaMaximaKm = distanciaMaximaKm;
    this.nombreCriterio = "UBICACION";
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getUbicacion()
        .estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm)).toList();
  }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
        return hecho.getUbicacion().estaCerca(this.ubicacion.getLatitud(), this.ubicacion.getLongitud(), this.distanciaMaximaKm);
    }
}
