package org.Agregador.services.impl;

import org.Agregador.helpers.HaversineUtil;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.ContenidoMultimediaDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.ContenidoMultimedia;
import org.Agregador.models.entities.Coleccion.Hecho;

import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IHechoService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;


import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    public NormalizadorStrings normalizador;
   // public HaversineUtil  haversine;

    public AServiceProxy serviceProxy;

    public HechoService(IHechoRepository hechoRepository, AServiceProxy serviceProxy, NormalizadorStrings normalizador){
        this.hechoRepository = hechoRepository;
        this.serviceProxy = serviceProxy;
        this.normalizador = normalizador;
    }

    @Override
    public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO){
        List<Hecho> hechos = hechoRepository.findAll();
        // Comentado para probar el test obtenerHechos en AgregadorPublicoTests
//        Mono<List<Hecho>> hechosProxy = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO);
//        if(hechosProxy  > 0)
//            hechos.addAll(hechosProxy);
//        serviceProxy.obtenerHechosProxy(paramsHechoInputDTO)
//
//                .filter(hechosProxy -> hechosProxy != null && !hechosProxy.isEmpty()) // Verifica que no esté vacío o null
//                .doOnNext(h -> System.out.println("CANTIDAD DE HECHOS OBTENIDOS " + h.size()))
//                .doOnNext(hechos::addAll)         // Acumula los hechos
//                .then()
//                .block();
        List<Hecho> hechosProxyList = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO)
                .filter(hechosProxy -> hechosProxy != null && !hechosProxy.isEmpty())
                .block();

        if (hechosProxyList != null) {
            System.out.println("Cantidad de hechos obtenidos: " + hechosProxyList.size());
            hechos.addAll(hechosProxyList);
        }
        // A ver... hasta que obtenerHechosProxy no termine de pedir todos los hechos el código no puede seguir; por eso el block(),
        // el hilo que ejecuta FiltrarPorParametros se queda esperando hasta que obtenerHechosProxy termine y luego sigue la línea 52.
        hechos = ColeccionService.getHechos(paramsHechoInputDTO, hechos, this.normalizador);
        if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
            double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
            double lon = Double.parseDouble(paramsHechoInputDTO.getLon());
            hechos = hechos.stream()
                    .filter(hecho -> hecho.getUbicacion().estaCerca(lat, lon, 10.0))
                    .toList();
        }
        return hechos.stream().map(this::hechoToDTO).toList();
    }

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
