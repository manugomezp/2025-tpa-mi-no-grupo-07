package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Service
public class HechoService {

    private final WebClient hechoWebClient;

    public HechoService(WebClient.Builder webClientBuilder) {
        this.hechoWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }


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
        return hechoWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("localhost")
                        .port(8001)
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
    //TODO REVISAR ESTO
    public Mono<List<HechoDTO>> obtenerHechos(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String latitud,
            String longitud
    ) {
        return hechoWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("localhost")
                        .port(8001)
                        .path("/hechos")
                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("latitud", Optional.ofNullable(latitud))
                        .queryParamIfPresent("longitud", Optional.ofNullable(longitud))
                        .build()//ACA EN EL BUILD NO VA NADA?
                )
                .retrieve()
                .bodyToFlux(HechoDTO.class)
                .collectList();
    }
    public Flux<HechoDTO> obtenerDetalleHecho(
            Long idHecho
    ) {
        return hechoWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("localhost")
                        .port(8001)
                        .path("/hechos/{identificador}")
                        .build(idHecho) //TODO ESTO ESTA BIEN?
                )
                .retrieve()
                .bodyToFlux(HechoDTO.class);
    }

}
