package __tpa_mi_no_grupo_07.models.repository;

import __tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import java.util.List;

public interface ISolicitudEliminacionRepository {

  public void guardar(SolicitudDeEliminacion solicitud);
  public void borrar(SolicitudDeEliminacion solicitud);
  public List<SolicitudDeEliminacion> buscarATodos();
  public SolicitudDeEliminacion buscarID(Long id);
}
