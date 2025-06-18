package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.DinamicoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AServiceDinamica {

    @Autowired
    public IHechoRepository hechoRepository;
    @Autowired
    public ICategoriaRepository categoriaRepository;
    private WebClient dinamicaWebClient;


    public AServiceDinamica(WebClient.Builder webClientBuilder) {
        // Por supuesto que no vamos a usar el url dummyJson, eso lo vemos más adelante.
        //this.estaticaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
        this.dinamicaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
    }

    public Mono<List<HechoInputDTO>> getHechosDinamica() {
        return dinamicaWebClient
                .get()
                .uri("/hechos")
                .retrieve()
                .bodyToMono(DinamicoJsonHechosResponseDTO.class)
                .map(DinamicoJsonHechosResponseDTO::getHechos);
    }



}
