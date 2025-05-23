package __tpa_mi_no_grupo_07.services;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.dtos.input.SolicitudEliminacionIntputDTO;
import __tpa_mi_no_grupo_07.models.dtos.output.HechoOutputDTO;
import __tpa_mi_no_grupo_07.models.dtos.output.SolicitudEliminacionOutputDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface IAgregadorService {

  public List<HechoOutputDTO> buscarHechos();

  public HechoOutputDTO buscarHechoPorID(Long hecho_id);

  public Boolean consultarFuentes();
//  public void actualizarColeccion();
//  public void actualizarColecciones();

  public Boolean solicitarEliminarHecho(SolicitudEliminacionIntputDTO solicitudDTO);

  public List<SolicitudEliminacionOutputDTO> VerSolicitudEliminarHechos();

  public Boolean verificarSolicitudEliminarHecho(SolicitudEliminacionIntputDTO solicitudDTO);

  public Integer refrescarColecciones();

}
