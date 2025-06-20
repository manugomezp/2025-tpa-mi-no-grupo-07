package __tpa_mi_no_grupo_07.services;

import java.util.List;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;

public interface IFuenteService {

    public void importarHechosDeFuente(Fuente fuente);

    public List<HechoDTO> buscarHechos();
    
}
