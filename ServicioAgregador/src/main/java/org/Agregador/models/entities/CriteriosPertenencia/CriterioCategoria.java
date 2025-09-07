package org.Agregador.models.entities.CriteriosPertenencia;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;
@Entity
@Table(name = "criterio_categoria")
@Getter
@NoArgsConstructor
public class CriterioCategoria extends CriterioPertenencia {

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "categoria_id", nullable = false)
  private Categoria categoria;

  @Column
  private  String nombreCriterio;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
    this.nombreCriterio = "CATEGORIA";
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream()
            .filter(hecho -> hecho.getCategoria().equals(this.categoria))
            .toList();
  }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
        return hecho.getCategoria().equals(this.categoria);
    }

}
