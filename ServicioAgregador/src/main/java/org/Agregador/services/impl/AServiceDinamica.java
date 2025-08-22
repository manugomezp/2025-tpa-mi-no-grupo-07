package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.HechoDinamicoDTO;
import org.Agregador.services.IAServiceDinamica;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AServiceDinamica implements IAServiceDinamica {
    private final WebClient dinamicaWebClient;

    public AServiceDinamica(WebClient.Builder webClientBuilder) {
        System.out.println(">>> Spring está creando AServiceDinamica con WebClientBuilder: " + webClientBuilder);
        this.dinamicaWebClient = webClientBuilder.baseUrl("http://localhost:8030").build();
    }


    @Override
    public Mono<List<HechoDinamicoDTO>> obtenerHechosDinamica() {
        return dinamicaWebClient
                .get()
                .uri("http://localhost:8030/hechos/dinamica")
                .retrieve()
                .bodyToFlux(HechoDinamicoDTO.class)
                .doOnNext(dto -> System.out.println("Recibido: " + dto.getId()))
                .collectList();
    }


}
