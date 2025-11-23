package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.CriterioDTO;
import org.ServicioFrontEnd.dto.DomainDTO.FuenteDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AuxService {
    private final WebClient auxWebClient;

    AuxService(WebClient.Builder webClientBuilder) {
        this.auxWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }
    // public Mono<List<FuenteDTO>> obtenerFuentes(){
    //    // TODO
    //     return null;
    // }

    public Mono<List<CriterioDTO>> obtenerCriterios(){
        return auxWebClient
                .get()
                .uri("http://localhost:8001/criterio-de-pertenencia")
                .retrieve()
                .bodyToFlux(CriterioDTO.class)
                .collectList();
    }
    public Mono<List<String>> obtenerCategorias(){
        // TODO
        return null;
    }

}
