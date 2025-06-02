package org.ServicioDinamico.models.repository;



import org.ServicioDinamico.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;

import java.util.List;

public interface ISolicitudEliminacionRepository {

  public void guardar(SolicitudDeEliminacion solicitud);
  public void borrar(SolicitudDeEliminacion solicitud);
  public List<SolicitudDeEliminacion> buscarATodos();
  public SolicitudDeEliminacion buscarID(Long id);
}
