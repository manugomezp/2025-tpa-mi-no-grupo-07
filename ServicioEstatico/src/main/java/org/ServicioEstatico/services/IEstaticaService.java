package org.ServicioEstatico.services;

import org.ServicioEstatico.models.dtos.output.HechoOutputDTO;
import org.ServicioEstatico.models.entities.Fuente;
import java.util.List;

public interface IEstaticaService {

  void cargar_dataset(String path);

  List<HechoOutputDTO> obtener_hechos();
}
