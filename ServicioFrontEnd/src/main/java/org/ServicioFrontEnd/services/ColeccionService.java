package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ColeccionService {

    private final WebClient coleccionWebClient;

    public ColeccionService(WebClient.Builder webClientBuilder) {
        this.coleccionWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }

    public Mono<List<ColeccionDTO>> obtenerColecciones() {
        return coleccionWebClient
                .get()
                .uri("http://localhost:8001/api/colecciones")
                .retrieve()
                .bodyToFlux(ColeccionDTO.class)
                .collectList();
    }
}
