package __tpa_mi_no_grupo_07.services;

import java.util.List;

import __tpa_mi_no_grupo_07.models.dtos.Fuente.RutaDTO;
import org.springframework.web.reactive.function.client.WebClient;

import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;

public interface IFuenteService {

     void importarHechosDeFuente(Fuente fuente);
     Long cargarFuente(String nombre, String ruta);
     void borrarHechos(List<HechoDTO> hechos);
     List<HechoDTO> buscarHechos();
     List<HechoDTO> buscarHechosDeFuente(String fuente_id);
     void borrarHecho(String hecho_id);
     void borrarFuente(Long fuente_id);
     List<Long> cargarFuentes(List<RutaDTO> rutas);

}
