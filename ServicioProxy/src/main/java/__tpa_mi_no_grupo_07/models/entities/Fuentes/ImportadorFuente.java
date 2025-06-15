package __tpa_mi_no_grupo_07.models.entities.Fuentes;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import java.util.List;


public interface ImportadorFuente {

    public List<HechoDTO> importarFuente(Fuente fuente);
    // public List<Hecho> importarHechosProxy();
    // public List<Hecho> importarColeccionProxy();
}