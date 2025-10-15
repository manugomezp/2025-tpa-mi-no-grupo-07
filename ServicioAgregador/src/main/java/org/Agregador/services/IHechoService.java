package org.Agregador.services;



import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;

import java.util.List;

public interface IHechoService {

    //public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO, int page, int size);
    public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO);

    public HechoOutputDTO mostrarHecho(Long id);
}