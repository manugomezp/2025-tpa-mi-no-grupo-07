package org.Agregador.services.impl;


import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.ContenidoMultimediaDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.dtos.output.PageResponse;
import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.ContenidoMultimedia;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;

import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IHechoService;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    public NormalizadorStrings normalizador;

    public AServiceProxy serviceProxy;

    public HechoService(IHechoRepository hechoRepository, AServiceProxy serviceProxy, NormalizadorStrings normalizador){
        this.hechoRepository = hechoRepository;
        this.serviceProxy = serviceProxy;
        this.normalizador = normalizador;
    }

//    public PageResponse<HechoOutputDTO> FiltrarPorParamsPaginados(QueryParamsHechoInputDTO params, Integer page, Integer size){
//        Pageable pageable = PageRequest.of(page, size/2);
//        Long total;
//
//        Page<Hecho> hechosPage = hechoRepository.filtrarPorParametros(
//                params.getCategoria(),
//                params.getFecha_reporte_desde(),
//                params.getFecha_reporte_hasta(),
//                params.getFecha_acontecimiento_desde(),
//                params.getFecha_acontecimiento_hasta(),
//                params.getProvincia(),
//                pageable
//        );
//
//        PageResponse<Hecho> hechosProxyPage = serviceProxy.obtenerHechosProxy(params, page, size/2)
//                .filter(Objects::nonNull)
//                .block();
//
//
//        List<HechoOutputDTO> hechosDTO = hechosPage.getContent().stream()
//                .map(this::hechoToDTO)
//                .toList();
//
//        if(hechosProxyPage != null) {
//            total = hechosProxyPage.getTotalElements() + hechosPage.getTotalElements();
//            List<HechoOutputDTO> hechosBDDMasProxy = hechosProxyPage.getContent().stream().map(this::hechoToDTO).collect(Collectors.toList());
//            hechosBDDMasProxy.addAll(hechosDTO);
//            return new PageResponse<>(hechosBDDMasProxy, page, size,total);
//        }
//        else {
//            total = hechosPage.getTotalElements();
//            return new PageResponse<>(hechosDTO, page, size,total);
//        }
//
//
//    }


    public Page<Hecho> paginarHechos(Integer page, Integer size, QueryParamsHechoInputDTO params ){
        Pageable pageable = PageRequest.of(page, size);

        return  hechoRepository.filtrarPorParametros(
                params.getCategoria(),
                params.getFecha_reporte_desde(),
                params.getFecha_reporte_hasta(),
                params.getFecha_acontecimiento_desde(),
                params.getFecha_acontecimiento_hasta(),
                params.getProvincia(),
                params.getFuente(),
                pageable);
    }

    @Override
    public PageResponse<HechoOutputDTO> FiltrarPorParamsPaginados(QueryParamsHechoInputDTO params, Integer page, Integer size){
        Long total;
        PageResponse<Hecho> hechosProxyPage;
        try {
            hechosProxyPage = serviceProxy.obtenerHechosProxy(params, page, size/2)
                    .filter(Objects::nonNull)
                    .block();
        } catch (Exception ex) {
            System.err.println("Error al conectar con el servicio proxy: " + ex.getMessage());
            hechosProxyPage = null;
        }

        if(hechosProxyPage != null && !hechosProxyPage.getContent().isEmpty()) {
            //NORMALIZAR HECHOS DE PROXY
            hechosProxyPage.getContent().forEach(hecho -> {hecho.setTitulo(normalizador.normalizar(hecho.getTitulo()));});
            hechosProxyPage.getContent().forEach(hecho -> {hecho.getCategoria().setTipo(normalizador.normalizar(hecho.getCategoria().getTipo()));});
            hechosProxyPage.getContent().forEach(hecho -> {hecho.getFuente().setNombre(normalizador.normalizar(hecho.getFuente().getNombre()));});


            Page<Hecho> hechosPageBDD = paginarHechos(page, size/2, params);
            total = hechosProxyPage.getTotalElements() + hechosPageBDD.getTotalElements();
            int totalPages = (int) Math.ceil((double) total / size);

            List<HechoOutputDTO> hechosBDDMasProxy = hechosProxyPage.getContent().stream().map(this::hechoToDTO).collect(Collectors.toList());
            hechosBDDMasProxy.addAll(hechosPageBDD.getContent().stream()
                    .map(this::hechoToDTO)
                    .toList());
            return new PageResponse<>(hechosBDDMasProxy, page, size, total, totalPages);
        }
        else {
            Page<Hecho> hechosPageBDD = paginarHechos(page, size, params);
            total = hechosPageBDD.getTotalElements();
            int totalPages = hechosPageBDD.getTotalPages(); // Si es Page de Spring Data

            return new PageResponse<>(hechosPageBDD.getContent().stream()
                    .map(this::hechoToDTO)
                    .toList(), page, size, total, totalPages);
        }
    }






//    @Override  // NO LIMITA A 500 HECHOS y hace OVERFLOW en el front
//    public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO){
//        List<Hecho> hechos = hechoRepository.findAll();
//        // Comentado para probar el test obtenerHechos en AgregadorPublicoTests
////        Mono<List<Hecho>> hechosProxy = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO);
////        if(hechosProxy  > 0)
////            hechos.addAll(hechosProxy);
////        serviceProxy.obtenerHechosProxy(paramsHechoInputDTO)
////
////                .filter(hechosProxy -> hechosProxy != null && !hechosProxy.isEmpty()) // Verifica que no esté vacío o null
////                .doOnNext(h -> System.out.println("CANTIDAD DE HECHOS OBTENIDOS " + h.size()))
////                .doOnNext(hechos::addAll)         // Acumula los hechos
////                .then()
////                .block();
//        List<Hecho> hechosProxyList = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO)
//                .filter(hechosProxy -> hechosProxy != null && !hechosProxy.isEmpty())
//                .block();
//
//        if (hechosProxyList != null) {
//            System.out.println("Cantidad de hechos obtenidos: " + hechosProxyList.size());
//            hechos.addAll(hechosProxyList);
//        }
//        // A ver... hasta que obtenerHechosProxy no termine de pedir todos los hechos el código no puede seguir; por eso el block(),
//        // el hilo que ejecuta FiltrarPorParametros se queda esperando hasta que obtenerHechosProxy termine y luego sigue la línea 52.
//        hechos = ColeccionService.getHechos(paramsHechoInputDTO, hechos, this.normalizador);
//        if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
//            double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
//            double lon = Double.parseDouble(paramsHechoInputDTO.getLon());
//            hechos = hechos.stream()
//                    .filter(hecho -> hecho.getUbicacion().estaCerca(lat, lon, 10.0))
//                    .toList();
//        }
//        return hechos.stream().map(this::hechoToDTO).toList();
//    }
////       TODO HACERLO DE ESTA FORMA
////        @Override
////        public List<HechoOutputDTO> FiltrarPorParametros(
////                QueryParamsHechoInputDTO paramsHechoInputDTO,
////                int page,  // Parámetro de paginación (ej: 0, 1, 2)
////                int size   // Parámetro de paginación (ej: 500)
////        ) {
////            // Cálculo del punto de inicio para la paginación
////            final int OFFSET = page * size;
////
////            // 1. Obtener hechos de la BBDD local (sin paginación aquí, para luego combinar)
////            // ADVERTENCIA: Este findAll() es el que puede causar problemas si la tabla es GIGANTE.
////            // Si la tabla es grande, deberías limitar esta consulta con Pageable.
////            List<Hecho> hechos = hechoRepository.findAll();
////
////            // 2. Obtener hechos del proxy
////            List<Hecho> hechosProxyList = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO)
////                    .filter(h -> h != null && !h.isEmpty())
////                    .block();
////
////            if (hechosProxyList != null) {
////                System.out.println("Cantidad de hechos obtenidos: " + hechosProxyList.size());
////                hechos.addAll(hechosProxyList);
////            }
////
////            // 3. Aplicar filtros internos (ColecciónService.getHechos y filtrado por Lat/Lon)
////            hechos = ColeccionService.getHechos(paramsHechoInputDTO, hechos, this.normalizador);
////
////            if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
////                double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
////                double lon = Double.parseDouble(paramsHechoInputDTO.getLon());
////                hechos = hechos.stream()
////                        .filter(hecho -> hecho.getUbicacion().estaCerca(lat, lon, 10.0))
////                        .toList();
////            }
////
////            // 4. Mapear y Aplicar Paginación (limitando la lista final)
////            // Si el OFFSET es mayor que el tamaño de la lista, devolvemos una lista vacía.
////            if (OFFSET >= hechos.size()) {
////                return List.of();
////            }
////
////            return hechos.stream()
////                    // Aplica el salto (offset)
////                    .skip(OFFSET)
////                    // Aplica el límite (size)
////                    .limit(size)
////                    // Mapea los elementos restantes a DTO
////                    .map(this::hechoToDTO)
////                    .toList();
////        }


    public HechoOutputDTO hechoToDTO(Hecho hecho) {
        HechoOutputDTO dto = new HechoOutputDTO();
        Optional.ofNullable(hecho.getId())
                .ifPresent(dto::setIdInterno);

        Optional.ofNullable(hecho.getTitulo())
                .ifPresent(dto::setTitulo);

        Optional.ofNullable(hecho.getDescripcion())
                .ifPresent(dto::setDescripcion);

        Optional.ofNullable(hecho.getCategoria())
                .map(Categoria::getTipo)
                .ifPresent(dto::setCategoria);

        Optional.ofNullable(hecho.getFuente())
                .map(Fuente::getNombre)
                .ifPresent(dto::setFuente);

        Optional.ofNullable(hecho.getUbicacion())
                .map(Ubicacion::getLatitud)
                .ifPresent(dto::setLatitud);

        Optional.ofNullable(hecho.getUbicacion())
                .map(Ubicacion::getLongitud)
                .ifPresent(dto::setLongitud);

        Optional.ofNullable(hecho.getFechaDelHecho())
                .map(f -> f.format(DateTimeFormatter.ISO_DATE_TIME))
                .ifPresent(dto::setFechaDelHecho);

        Optional.ofNullable(hecho.getFechaDeCarga())
                .map(f -> f.format(DateTimeFormatter.ISO_DATE_TIME))
                .ifPresent(dto::setFechaDeCarga);

        Optional.ofNullable(hecho.getFechaActualizacion())
                .map(f -> f.format(DateTimeFormatter.ISO_DATE_TIME))
                .ifPresent(dto::setFechaDeActualizacion);

        Optional.ofNullable(hecho.getContenidosMultimedia())
                .map(list -> list.stream()
                        .map(this::mappearCMDTO)
                        .toList())
                .ifPresent(dto::setCmDTO);

        return dto;
    }

    private ContenidoMultimediaDTO mappearCMDTO (ContenidoMultimedia contenidoMultimedia){
        ContenidoMultimediaDTO cmDTO = new ContenidoMultimediaDTO();

        cmDTO.setRuta(contenidoMultimedia.getRuta());
        cmDTO.setTipo(contenidoMultimedia.getTipo().toString());

        return cmDTO;
    }

    @Override
    public HechoOutputDTO mostrarHecho(Long id){
        return this.hechoToDTO(this.hechoRepository.findById(id).get());
    }
}
