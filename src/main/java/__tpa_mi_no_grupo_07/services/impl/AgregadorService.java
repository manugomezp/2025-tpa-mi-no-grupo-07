package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.dtos.input.SolicitudEliminacionIntputDTO;
import __tpa_mi_no_grupo_07.models.dtos.output.HechoOutputDTO;
import __tpa_mi_no_grupo_07.models.dtos.output.SolicitudEliminacionOutputDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.SolicitudDeEliminacion;
import __tpa_mi_no_grupo_07.models.entities.SolicitudDeEliminacion.TipoEstado;
import __tpa_mi_no_grupo_07.models.entities.Usuario.Usuario;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.IAgregadorService;
import java.util.List;

public class AgregadorService implements IAgregadorService {
  private IHechoRepository hechoRepository;

  @Override
  public List<HechoOutputDTO> buscarHechos() {
    var hechos = this.hechoRepository.buscarATodos();
    return hechos.stream().map(this::hechoToDTO).toList();
  }

  @Override
  public HechoOutputDTO buscarHechoPorID(Long hecho_id) {
    var hecho = this.hechoRepository.buscarID(hecho_id);
    return hechoToDTO(hecho);
  }

  private HechoOutputDTO hechoToDTO(Hecho hecho) {
    var hechoDTO = new HechoOutputDTO();
    hechoDTO.setId(hecho.getId());
    hechoDTO.setCategoria(hecho.getCategoria().getTipo());
    hechoDTO.setFechaDelHecho(hecho.getFechaDelHecho().toString());
    hechoDTO.setDescripcion(hecho.getDescripcion());
    hechoDTO.setLatitud(hecho.getUbicacion().getLatitud());
    hechoDTO.setLongitud(hecho.getUbicacion().getLongitud());
    hechoDTO.setTitulo(hecho.getTitulo());
    hechoDTO.setFechaDeCarga(hecho.getFechaDeCarga().toString());
    hechoDTO.setFechaDeActualizacion(hecho.getFechaActualizacion().toString());
    return hechoDTO;
  }

  @Override
  public Boolean consultarFuentes() {
    return null;
  }

  @Override
  public Boolean solicitarEliminarHecho(SolicitudEliminacionIntputDTO solicitud) {
    Hecho hecho = hechoRepository.buscarID(hecho_id);
    new SolicitudDeEliminacion(hecho)
    return;
  }

  private SolicitudDeEliminacion DTOToSolicitudEliminacion(SolicitudEliminacionIntputDTO solicitud) {
    Long hecho_id = solicitud.getHecho_id();
    String descripcion = solicitud.getDescripcion();
    String nombreUsuario = solicitud.getSolicitante();
    return Solicitud = new SolicitudDeEliminacion(hecho_id, descripcion, nombreUsuario, TipoEstado.PENDIENTE);
  }

  @Override
  public List<SolicitudEliminacionOutputDTO> VerSolicitudEliminarHechos() {
    return List.of();
  }

  @Override
  public Boolean verificarSolicitudEliminarHecho(Long hecho_id) {
    return null;
  }
}
