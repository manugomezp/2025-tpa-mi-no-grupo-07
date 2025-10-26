package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.CriterioDTO;
import org.ServicioFrontEnd.dto.DomainDTO.FuenteDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AuxService {
    public Mono<List<FuenteDTO>> obtenerFuentes(){
       // TODO
        return null;
    }
    public Mono<List<CriterioDTO>> obtenerCriterios(){
        // TODO
        return null;
    }
    public Mono<List<String>> obtenerCategorias(){
        // TODO
        return null;
    }

}
