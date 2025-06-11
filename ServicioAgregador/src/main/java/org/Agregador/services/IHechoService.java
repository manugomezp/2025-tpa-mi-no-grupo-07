package org.Agregador.services;


import org.Agregador.models.dtos.input.HechoInputDTO;

public interface IHechoService {

    //private IHechoRepository hechoRepository;

    //HechoOutputDTO subirHecho(HechoInputDTO hechoInputDTO);

    void subirHecho(HechoInputDTO hechoInputDTO);

}