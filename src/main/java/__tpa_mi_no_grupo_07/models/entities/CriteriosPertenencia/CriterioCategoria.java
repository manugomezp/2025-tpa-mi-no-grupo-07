package __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import lombok.Getter;

import java.util.List;
@Getter
public class CriterioCategoria implements CriterioDePertenencia {

  private Long id;
  private Categoria categoria;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  @Override
  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream()
            .filter(hecho -> hecho.getCategoria().equals(this.categoria))
            .toList();
  }

}
