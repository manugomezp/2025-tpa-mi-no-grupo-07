package org.Agregador.services.impl;

import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAgregadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AgregadorService implements IAgregadorService {

  @Autowired
  private IHechoRepository hechoRepository;


  @Autowired
  private IColeccionesRepository coleccionesRepository;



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


  public void refrescarColecciones(){
      // Traemos los hechos no procesados, y las colecciones
      List<Hecho> hechos_no_procesados = this.hechoRepository.buscarNoProcesados();
      List<Coleccion> colecciones = this.coleccionesRepository.buscarATodos();
      //Agregamos los hechos que correspondan a cada coleccion y las guardamos(actualizamos)
      colecciones.forEach(coleccion -> {coleccion.agregarHechos(hechos_no_procesados);});
      colecciones.forEach(coleccion -> coleccionesRepository.actualizarColeccion(coleccion));
      // Seteamos los hechos como procesados, y los actualizamos
      hechos_no_procesados.forEach(hecho -> hecho.setProcesado(true));
      hechos_no_procesados.forEach(hecho -> hechoRepository.actualizar(hecho));
  }

}

