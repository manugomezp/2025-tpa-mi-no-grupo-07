package org.ServicioDinamico.services;

import org.ServicioDinamico.models.dtos.input.HechoInputDTO;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


public interface IHechoService {

    //private IHechoRepository hechoRepository;

    //HechoOutputDTO subirHecho(HechoInputDTO hechoInputDTO);

    void subirHecho(HechoInputDTO hechoInputDTO);

}
