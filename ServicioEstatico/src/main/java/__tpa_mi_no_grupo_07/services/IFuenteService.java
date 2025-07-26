package __tpa_mi_no_grupo_07.services;

import java.util.List;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;

public interface IFuenteService {

    void importarHechosDeFuente(Fuente fuente);

    public void cargarFuente(FuenteDTO fuenteDTO);

    public List<HechoDTO> buscarHechos();

    public void borrarHechos(List<HechoDTO> hechos);

    Fuente DTOToFuente(FuenteDTO fuente);



    
}
