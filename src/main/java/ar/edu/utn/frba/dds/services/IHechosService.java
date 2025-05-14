package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.dtos.HechoInputDTO;
import ar.edu.utn.frba.dds.models.dtos.HechoOutputDTO;
import ar.edu.utn.frba.dds.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IHechosService {

      //HechoOutputDTO subirHecho(HechoInputDTO hechoInputDTO);
      void subirHecho(HechoInputDTO hechoInputDTO);

}
