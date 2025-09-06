package org.Agregador.models.entities.CriteriosPertenencia;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;
@Entity
@Table(name = "criterio_titulo")
@Getter
@NoArgsConstructor
public class CriterioTitulo extends CriterioPertenencia {

  private Long id;
  private String titulo;

  public CriterioTitulo(String titulo) {
    this.titulo = titulo;
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getTitulo().equals(this.titulo)).toList();
  }

    @Override
    public Boolean cumpleCriterio(Hecho hecho) {
        return hecho.getTitulo().equals(this.titulo);
    }
}
