package org.ServicioEstatico.services.impl;

import org.ServicioEstatico.models.dtos.output.HechoOutputDTO;
import org.ServicioEstatico.models.entities.AdapterImportadorCSV;
import org.ServicioEstatico.models.entities.Coleccion.Hecho;
import org.ServicioEstatico.models.repository.IHechoRepository;
import org.ServicioEstatico.services.IEstaticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstaticaService implements IEstaticaService {

  @Autowired
  private IHechoRepository hechoRepository;

  @Override
  public void cargar_dataset(String path) {
    AdapterImportadorCSV adapterImportadorCSV = new AdapterImportadorCSV();

    hechoRepository.guardar(adapterImportadorCSV.importarFuente(path));
  }

  @Override
  public List<HechoOutputDTO> obtener_hechos() {
    return this.hechoRepository
        .buscarNoProcesados()
        .stream()
        .map(this::hechoOutputDTO)
        .toList();
  }

  private HechoOutputDTO hechoOutputDTO(Hecho hecho) {
    HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
    hechoOutputDTO.setId(hecho.getId());
    hechoOutputDTO.setTitulo(hecho.getTitulo());
    hechoOutputDTO.setDescripcion(hecho.getDescripcion());
    hechoOutputDTO.setCategoria(hecho.getCategoria().getTipo());
    hechoOutputDTO.setLatitud(hecho.getLatitud());
    hechoOutputDTO.setLongitud(hecho.getLongitud());
    hechoOutputDTO.setFechaDelHecho(hecho.getFechaDelHecho().toString());
    hechoOutputDTO.setFechaDeCarga(hecho.getFechaDeCarga().toString());
    hechoOutputDTO.setFechaDeActualizacion(hecho.getFechaActualizacion().toString());
    return hechoOutputDTO;
  }
}
