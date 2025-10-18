package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.dto.DomainDTO.PageResponse;
import org.ServicioFrontEnd.dto.DomainDTO.RutaDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class HechoService {

    private final WebClient agregadorWebClient;  // Para obtener hechos (8001)
    private final WebClient dinamicoWebClient;   // Para crear hechos (8030)
    private final WebClient estaticoWebClient;   // Para carga de fuentes (8020)

    private final Set<String> categoriasGuardadas = Collections.synchronizedSet(new java.util.HashSet<>());
    private final Set<String> provinciasGuardadas = Collections.synchronizedSet(new java.util.HashSet<>());

    public HechoService(WebClient.Builder webClientBuilder) {
        this.agregadorWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
        this.dinamicoWebClient = webClientBuilder.baseUrl("http://localhost:8030").build();
        this.estaticoWebClient = webClientBuilder.baseUrl("http://localhost:8020").build();
    }

    private void actualizarListasLocales(List<HechoDTO> hechos) {
        if (hechos == null || hechos.isEmpty()) return;

        hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.isBlank())
                .forEach(categoriasGuardadas::add);

        hechos.stream()
                .map(HechoDTO::getProvincia)
                .filter(p -> p != null && !p.isBlank())
                .forEach(provinciasGuardadas::add);
    }

    public Set<String> getCategoriasGuardadas() {
        return Set.copyOf(categoriasGuardadas);
    }

    public Set<String> getProvinciasGuardadas() {
        return Set.copyOf(provinciasGuardadas);
    }

    // Crear hecho - usa DINAMICO (8030)
    public Mono<Void> crearHecho(HechoDTO hechoDTO) {
        return dinamicoWebClient
                .post()
                .uri("/hecho")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(hechoDTO)
                .retrieve()
                .bodyToMono(Void.class);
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

    public Mono<List<Long>> cargarFuenteCSV(String nombreFuente, MultipartFile archivo) {
        RutaDTO rutaDTO = new RutaDTO();
        rutaDTO.setNombre(nombreFuente);
        rutaDTO.setRuta(archivo.getOriginalFilename());

        return estaticoWebClient
                .post()
                .uri("/fuentes")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(List.of(rutaDTO))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Long>>() {});
    }

    public Mono<List<HechoDTO>> obtenerHechos(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String provincia,
            Integer page,
            Integer size
    ) {
       // final Integer PAGE_NUMBER = 0;
       // final Integer PAGE_SIZE = 25; //ESTO ES CUANTOS HECHOS PEDIS, NO EL TAMAÑO DE PAG TODO!!

        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos")

                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("provincia", Optional.ofNullable(provincia))
                        .queryParam("page", page)
                        .queryParam("size", size)
                        .build()
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PageResponse<HechoDTO>>() {})
                .map(PageResponse::getContent)
                .doOnNext(this::actualizarListasLocales)
                .onErrorReturn(Collections.emptyList());
    }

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
                        // --> CORRECCIÓN: usar "provincia" (antes estaba "latitud")
                        .queryParamIfPresent("provincia", Optional.ofNullable(provincia))
                        .build(idColeccion)
                )
                .retrieve()
                .bodyToFlux(HechoDTO.class)
                .collectList()
                .doOnNext(this::actualizarListasLocales)
                .onErrorReturn(Collections.emptyList());
    }
}
