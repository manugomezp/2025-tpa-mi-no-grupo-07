package org.Agregador.services;



import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IHechoService {

    List<Hecho> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO);

}