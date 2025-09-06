package org.Agregador.models.entities.CriteriosPertenencia;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "criterio_fecha")
@Getter
public class CriterioFecha extends CriterioPertenencia {

  private Long id;
  private final LocalDateTime fecha_inicial;
  private final LocalDateTime fecha_final;
  private final String nombreCriterio;

  public CriterioFecha(LocalDateTime fecha_inicial, LocalDateTime fecha_final) {
    this.fecha_final = fecha_final;
    this.fecha_inicial = fecha_inicial;
    this.nombreCriterio = "FECHA";
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getFechaDelHecho().isBefore(fecha_final) &&
        hecho.getFechaDelHecho().isAfter(fecha_inicial)).toList();
  }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
        return hecho.getFechaDelHecho().isBefore(fecha_final) &&
                hecho.getFechaDelHecho().isAfter(fecha_inicial);
    }
}
