package __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Fuentes;

import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.Coleccion.Hecho;
import java.util.List;


public interface ImportadorFuente {

    public List<Hecho> importarCSV(Fuente fuente);
}