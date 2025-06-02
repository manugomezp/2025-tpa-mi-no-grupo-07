package org.ServicioDinamico.models.repository.impl;


import org.ServicioDinamico.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.ServicioDinamico.models.repository.ISolicitudEliminacionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Repository
public class SolicitudEliminacionRepository implements ISolicitudEliminacionRepository {
  private List<SolicitudDeEliminacion> solicitudes;

  public SolicitudEliminacionRepository(){
    this.solicitudes = new ArrayList<>();
  }

  @Override
  public void guardar(SolicitudDeEliminacion solicitud) {
    solicitud.setId((long) this.solicitudes.size());
    this.solicitudes.add(solicitud);
  }

  @Override
  public void borrar(SolicitudDeEliminacion solicitud) {
    this.solicitudes.remove(solicitud);
  }

  @Override
  public List<SolicitudDeEliminacion> buscarATodos() {
    return this.solicitudes;
  }

  @Override
  public SolicitudDeEliminacion buscarID(Long id) {
    return solicitudes.stream().filter(s -> Objects.equals(s.getId(), id))
        .findFirst()
        .orElse(null);
  }
}
