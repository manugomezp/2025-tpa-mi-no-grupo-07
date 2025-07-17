package org.Agregador.services;


import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;

import java.util.List;

public interface IColeccionService {
     void crearColeccion(ColeccionInputDTO coleccionInputDTO);
     List<ColeccionOutputDTO> devuelveColeccionesDisponibles();
}
