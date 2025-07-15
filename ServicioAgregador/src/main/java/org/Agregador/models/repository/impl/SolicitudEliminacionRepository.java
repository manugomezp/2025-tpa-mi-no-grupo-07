package org.Agregador.models.repository.impl;


import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.repository.ISolicitudEliminacionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class SolicitudEliminacionRepository implements ISolicitudEliminacionRepository {
  private List<SolicitudDeEliminacion> solicitudes;

  private  final AtomicLong idGenerator = new AtomicLong(1);


  public SolicitudEliminacionRepository(){
    this.solicitudes = new ArrayList<>();
  }

  @Override
  public void guardar(SolicitudDeEliminacion solicitud) {
    solicitud.setId(idGenerator.getAndIncrement());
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
