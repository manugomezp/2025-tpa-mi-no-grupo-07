package org.ServicioEstadisticas.services.impl;

import org.ServicioEstadisticas.models.dtos.input.ColeccionInputDTO;
import org.ServicioEstadisticas.services.IColeccionService;
import org.ServicioEstadisticas.services.IHechoService;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

import java.util.List;

public class ColeccionService implements IColeccionService {
    IHechoService hechoService;
    private final WebClient agregadorWebClient;

    public ColeccionService(WebClient.Builder webClientBuilder){
        System.out.println(">>> Spring está creando ColeccionService con WebClientBuilder: " + webClientBuilder);
        this.agregadorWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }

    @Override
    public void procesarColecciones() {
        Mono<List<ColeccionInputDTO>> colecciones = obtenerColecciones();
        colecciones.subscribe(lista_colecciones -> hechoService.procesar_hechos(lista_colecciones));
    }


    @Override
    public Mono<List<ColeccionInputDTO>> obtenerColecciones() {
        return agregadorWebClient
                .get()
                .uri("http://localhost:8001/estadisticas/colecciones")
                .retrieve()
                .bodyToFlux(ColeccionInputDTO.class)
                .doOnNext(dto -> System.out.println("Recibido: " + dto.getId()))
                .collectList();
    }
}
