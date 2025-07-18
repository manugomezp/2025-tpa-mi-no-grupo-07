package org.Agregador.services;


import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IColeccionService {
     void crearColeccion(ColeccionInputDTO coleccionInputDTO);
     List<ColeccionOutputDTO> devuelveColeccionesDisponibles();
     List<HechoOutputDTO> filtrarHechosDeColeccion(Long idColeccion, QueryParamsHechoInputDTO paramsHechoInputDTO);
     Boolean cambiarConsenso(String idColeccion,String nuevoConsenso);
     void eliminarColeccion(Long id);
     void actualizarColeccion(ColeccionInputDTO coleccionInputDTO);
}
