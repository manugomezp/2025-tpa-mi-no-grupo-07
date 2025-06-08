package __tpa_mi_no_grupo_07.models.repository.impl;

import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import __tpa_mi_no_grupo_07.models.repository.ISolicitudEliminacionRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Repository;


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
