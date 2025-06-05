package org.Agregador.services;


import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IAgregadorService {

  public List<HechoOutputDTO> buscarHechos();

  public HechoOutputDTO buscarHechoPorID(Long hecho_id);

  public void refrescarColecciones();

  void eliminarHecho(Long hechoId);
}
