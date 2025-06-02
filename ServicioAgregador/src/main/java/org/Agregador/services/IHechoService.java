package org.Agregador.services;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;


public interface IHechoService {

    //private IHechoRepository hechoRepository;

    //HechoOutputDTO subirHecho(HechoInputDTO hechoInputDTO);

    void subirHecho(HechoInputDTO hechoInputDTO);

}