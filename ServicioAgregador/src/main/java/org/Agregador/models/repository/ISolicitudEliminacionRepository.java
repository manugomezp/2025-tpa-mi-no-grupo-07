package org.Agregador.models.repository;

import org.Agregador.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import org.Agregador.models.entities.SolicitudDeEliminacion.TipoEstado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudEliminacionRepository extends JpaRepository<SolicitudDeEliminacion, Long> {

  List<SolicitudDeEliminacion> findByTipoEstado(TipoEstado tipoEstado);
}