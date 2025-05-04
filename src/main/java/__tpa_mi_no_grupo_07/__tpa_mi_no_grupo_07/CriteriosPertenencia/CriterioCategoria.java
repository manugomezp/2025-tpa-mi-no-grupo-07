package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Coleccion.Categoria;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Coleccion.Hecho;
import java.util.List;

public class CriterioCategoria implements CriterioDePertenencia {

  private Categoria categoria;

  public CriterioCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getCategoria().equals(this.categoria))
        .toList();
  }

}
