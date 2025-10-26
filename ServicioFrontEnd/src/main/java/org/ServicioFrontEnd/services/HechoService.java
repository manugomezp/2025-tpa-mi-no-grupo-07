package org.ServicioFrontEnd.services;

import lombok.Getter;
import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.dto.DomainDTO.PageResponse;
import org.ServicioFrontEnd.dto.DomainDTO.RutaDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
public class HechoService {

    private final WebClient agregadorWebClient;  // Para obtener hechos (8001)
    private final WebClient dinamicoWebClient;   // Para crear hechos (8030)
    private final WebClient estaticoWebClient;   // Para carga de fuentes (8020)

    private final Set<String> categoriasGuardadas = Collections.synchronizedSet(new java.util.HashSet<>());
    // 💥 Usamos el Set estático inmutable
    // 💥 MODIFICACIÓN CLAVE: Inicialización estática de provincias
    @Getter
    private final Set<String> provinciasGuardadas;

    public HechoService(WebClient.Builder webClientBuilder) {
        this.agregadorWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
        this.dinamicoWebClient = webClientBuilder.baseUrl("http://localhost:8030").build();
        this.estaticoWebClient = webClientBuilder.baseUrl("http://localhost:8020").build();
        this.provinciasGuardadas = Set.of("Ciudad Autónoma de Buenos Aires", "Buenos Aires", "Córdoba", "Santa Fe", "Mendoza", "San Juan", "San Luis", "La Rioja", "Jujuy", "Salta", "Tucumán", "Catamarca", "La Pampa", "Río Negro", "Chubut", "Santa Cruz", "Tierra del Fuego, Antártida e Islas del Atlántico Sur", "Santiago del Estero", "Formosa", "Chaco", "Corrientes", "Misiones", "Entre Ríos", "Neuquén", "Desconocida");
    }

    private void actualizarListasLocales(List<HechoDTO> hechos) {
        if (hechos == null || hechos.isEmpty()) return;

        hechos.stream()
                .map(HechoDTO::getCategoria)
                .filter(c -> c != null && !c.isBlank())
                .forEach(categoriasGuardadas::add);

        // 💥 REMOVER: Ya no actualizamos provincias basadas en los DTOs, usamos el Set estático.
        // hechos.stream()
        //         .map(HechoDTO::getProvincia)
        //         .filter(p -> p != null && !p.isBlank())
        //         .forEach(provinciasGuardadas::add);
    }

    public Set<String> getCategoriasGuardadas() {
        return Set.copyOf(categoriasGuardadas);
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

    // Hechos generales paginados
    public Mono<PageResponse<HechoDTO>> obtenerHechosPaginados(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String provincia,
            int page,
            int size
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
                        .queryParamIfPresent("provincia", Optional.ofNullable(provincia))
                        .queryParam("page", page)
                        .queryParam("size", size)
                        .build()
                )
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PageResponse<HechoDTO>>() {})
                .doOnNext(pr -> actualizarListasLocales(pr.getContent()))
                .onErrorReturn(new PageResponse<>(Collections.emptyList(), page, size, 0L));
    }

    // Hechos de UNA coleccion paginados
    public Mono<PageResponse<HechoDTO>> obtenerHechosDeColeccionPaginados(
            Long idColeccion,
            String modoNavegacion,
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String provincia,
            int page,
            int size
    ) {
        // Si el modoNav es "IRRESTRICTA", lo enviamos explícitamente porque el backend lo puede necesitar
        // cuando está con paginación, o si no lo convertimos a null para que se omita (como en el método general).
        // Dejamos la versión que NO lo omite para resolver el conflicto de la paginación.
        String modoParaBackend = modoNavegacion;

        // Si quieres que el parámetro se omita cuando es IRRESTRICTA (si el backend lo permite)
        // String modoParaBackend = "IRRESTRICTA".equalsIgnoreCase(modoNavegacion) ? null : modoNavegacion;


        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/colecciones/{identificador}/hechos")

                        // CLAVE: Enviamos modoNav explícitamente si no es null.
                        .queryParamIfPresent("modoNav", Optional.ofNullable(modoParaBackend))

                        // Los demás filtros se mantienen usando Optional.ofNullable
                        .queryParamIfPresent("categoria", Optional.ofNullable(categoria))
                        .queryParamIfPresent("fecha_reporte_desde", Optional.ofNullable(fechaReporteDesde))
                        .queryParamIfPresent("fecha_reporte_hasta", Optional.ofNullable(fechaReporteHasta))
                        .queryParamIfPresent("fecha_acontecimiento_desde", Optional.ofNullable(fechaAcontecimientoDesde))
                        .queryParamIfPresent("fecha_acontecimiento_hasta", Optional.ofNullable(fechaAcontecimientoHasta))
                        .queryParamIfPresent("provincia", Optional.ofNullable(provincia))
                        .queryParam("page", page)
                        .queryParam("size", size)
                        .build(idColeccion) // CLAVE: Usamos el ID en el Path
                )
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<PageResponse<HechoDTO>>() {})
                .doOnNext(pr -> actualizarListasLocales(pr.getContent()))
                .onErrorReturn(new PageResponse<>(Collections.emptyList(), page, size, 0L));
    }




    /// DEJAR CON FIRMAS VIEJAS PARA MAPA!!!
    ///
    public Mono<List<HechoDTO>> obtenerHechos(
            String categoria,
            String fechaReporteDesde,
            String fechaReporteHasta,
            String fechaAcontecimientoDesde,
            String fechaAcontecimientoHasta,
            String provincia
    ) {
        final Integer PAGE_NUMBER = 0;
        final Integer PAGE_SIZE = 20; //ESTO ES CUANTOS HECHOS PEDIS, NO EL TAMAÑO DE PAG TODO!!

        return agregadorWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hechos")
                        .queryParam("page", PAGE_NUMBER)
                        .queryParam("size", PAGE_SIZE)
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