package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.CriteriosPertenencia;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Coleccion.Hecho;
import java.util.List;

public class CriterioTitulo implements CriterioDePertenencia {

  private String titulo;

  public CriterioTitulo(String titulo) {
    this.titulo = titulo;
  }

  public List<Hecho> cumpleCriterio(List<Hecho> hechos) {
    return hechos.stream().filter(hecho -> hecho.getTitulo().equals(this.titulo)).toList();
  }
}
