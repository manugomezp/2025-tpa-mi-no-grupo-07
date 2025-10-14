package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Service
public class HechoService {

    private final WebClient agregadorWebClient;  // Para obtener hechos (8001)
    private final WebClient dinamicoWebClient;   // Para crear hechos (8030)

    public HechoService(WebClient.Builder webClientBuilder) {
        this.agregadorWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
        this.dinamicoWebClient = webClientBuilder.baseUrl("http://localhost:8030").build();
    }

    // Crear hecho - usa DINAMICO (8030)
    public Mono<Void> crearHecho(HechoDTO hechoDTO) {
        return dinamicoWebClient
                .post()
                .uri("/hecho")  // Endpoint del dinámico
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(hechoDTO)
                .retrieve()
                .bodyToMono(Void.class);
    }

    // Obtener hechos - usa AGREGADOR (8001)
    public Mono<List<HechoDTO>> obtenerHechosDeColeccion(
            Long idColeccion,
            String modoNavegacion,
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String latitud,
            String longitud
    ) {
        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/colecciones/{identificador}/hechos")
                        .queryParamIfPresent("modoNav", Optional.ofNullable(modoNavegacion))
                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("latitud", Optional.ofNullable(latitud))
                        .queryParamIfPresent("longitud", Optional.ofNullable(longitud))
                        .build(idColeccion)
                )
                .retrieve()
                .bodyToFlux(HechoDTO.class)
                .collectList();
    }

    public Mono<List<HechoDTO>> obtenerHechos(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String latitud,
            String longitud
    ) {
        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos")
                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("latitud", Optional.ofNullable(latitud))
                        .queryParamIfPresent("longitud", Optional.ofNullable(longitud))
                        .build()
                )
                .retrieve()
                .bodyToFlux(HechoDTO.class)
                .collectList();
    }

    public Mono<HechoDTO> obtenerDetalleHecho(Long idHecho) {
        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos/{identificador}")
                        .build(idHecho)
                )
                .retrieve()
                .bodyToMono(HechoDTO.class);
    }
}