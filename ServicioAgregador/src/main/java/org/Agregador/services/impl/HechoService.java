package org.Agregador.services.impl;

import org.Agregador.helpers.HaversineUtil;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;

import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IHechoService;
import org.springframework.stereotype.Service;


import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class HechoService implements IHechoService {

    private final IHechoRepository hechoRepository;
    public NormalizadorStrings normalizador;
    public HaversineUtil  haversine;

    public AServiceProxy serviceProxy;

    public HechoService(IHechoRepository hechoRepository, AServiceProxy serviceProxy,
                            HaversineUtil haversine, NormalizadorStrings normalizador){
        this.hechoRepository = hechoRepository;
        this.haversine = haversine;
        this.serviceProxy = serviceProxy;
        this.normalizador = normalizador;
    }

    @Override
    public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO){
        List<Hecho> hechos = hechoRepository.buscarATodos();
        // TODO Por ahora rompemos el sincronismo con el .block()
        // Comentado para probar el test obtenerHechos en AgregadorPublicoTests
//        List<Hecho> hechosProxy = serviceProxy.obtenerHechosProxy(paramsHechoInputDTO).block();
//        if(hechosProxy != null)
//            hechos.addAll(hechosProxy);
//        hechos = ColeccionService.getHechos(paramsHechoInputDTO, hechos, this.normalizador);
        //NO SE XQ EL HAVERSINE ACA NO ANDA. REEMPLACE CON LA FUNCION QUE HABIA HECHO ANTES EN UBICACION
//        if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
//            double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
//            double lon = Double.parseDouble(paramsHechoInputDTO.getLon());
//            hechos = hechos.stream().filter(hecho -> this.haversine.estaDentroDelRadio
//                    (lat, lon, hecho.getUbicacion().getLatitud(), hecho.getUbicacion().getLongitud(),10.0)).toList();
//        }
        if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
            double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
            double lon = Double.parseDouble(paramsHechoInputDTO.getLon());

            hechos = hechos.stream()
                    .filter(hecho -> hecho.getUbicacion().estaCerca(lat, lon, 10.0))  // Usamos el método de la clase Ubicacion
                    .toList();
        }
        return hechos.stream().map(this::hechoToDTO).toList();
    }

    public HechoOutputDTO hechoToDTO(Hecho hecho){
        return new HechoOutputDTO(
                hecho.getId().toString(), hecho.getTitulo(), hecho.getDescripcion(), hecho.getCategoria().getTipo(),
                String.valueOf(hecho.getUbicacion().getLatitud()), String.valueOf(hecho.getUbicacion().getLongitud()),
                hecho.getFechaDelHecho().format(DateTimeFormatter.ISO_DATE_TIME), hecho.getFechaDeCarga().format(DateTimeFormatter.ISO_DATE_TIME));

    }
}
