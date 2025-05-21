package __tpa_mi_no_grupo_07.services;

import java.util.List;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;

public interface IFuenteService {

    List<Hecho> importarHechosDeFuente(Fuente fuente);
    
}
