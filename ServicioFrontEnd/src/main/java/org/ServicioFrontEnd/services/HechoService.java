package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.dto.DomainDTO.PageResponse;
import org.ServicioFrontEnd.dto.DomainDTO.RutaDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class HechoService {

    private final WebClient agregadorWebClient;  // Para obtener hechos (8001)
    private final WebClient dinamicoWebClient;   // Para crear hechos (8030)
    private final WebClient estaticoWebClient;   // Nuevo: Para carga de fuentes (8020)

    public HechoService(WebClient.Builder webClientBuilder) {
        this.agregadorWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
        this.dinamicoWebClient = webClientBuilder.baseUrl("http://localhost:8030").build();
        this.estaticoWebClient = webClientBuilder.baseUrl("http://localhost:8020").build();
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
            String provincia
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
                        .queryParamIfPresent("latitud", Optional.ofNullable(provincia))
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
            String provincia
            //,Integer PAGE_NUMBER
    ){
        // Definimos la paginación fija para la primera página y un tamaño máximo.
        final Integer PAGE_NUMBER = 0;
        final Integer PAGE_SIZE = 200; // Limite a 500 hechos para reducir la carga inicial

        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos")
                        // Implementación de Paginación para limitar la carga
                        .queryParam("page", PAGE_NUMBER)
                        .queryParam("size", PAGE_SIZE)
                        // Filtros existentes
                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("provincia", Optional.ofNullable(provincia))
                        .build()
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PageResponse<HechoDTO>>() {})
                .map(PageResponse::getContent) // 👈 te quedás solo con la lista interna
                .onErrorReturn(Collections.emptyList()); // por si el servicio externo falla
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

    // Cargar CSV al módulo estático
    public Mono<List<Long>> cargarFuenteCSV(String nombreFuente, MultipartFile archivo) {
        // Crear el RutaDTO con la información de la fuente
        RutaDTO rutaDTO = new RutaDTO();
        rutaDTO.setNombre(nombreFuente);
        rutaDTO.setRuta(archivo.getOriginalFilename()); // O la ruta donde guardaste el archivo

        return estaticoWebClient
                .post()
                .uri("/fuentes")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(List.of(rutaDTO))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Long>>() {});
    }
}