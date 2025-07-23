package org.Agregador.services.impl;

import org.Agregador.helpers.HaversineUtil;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    public NormalizadorStrings normalizador;
    @Autowired
    public HaversineUtil  haversine;

    @Autowired
    public AServiceProxy serviceProxy;

    @Override
    public List<HechoOutputDTO> FiltrarPorParametros(QueryParamsHechoInputDTO paramsHechoInputDTO){
        List<Hecho> hechos = hechoRepository.buscarATodos();
        // TODO AGREGAR HEHCOS PROXY EN TIEMPO REAL
        /*List<Hecho> hechosProxy = new CopyOnWriteArrayList<>(); // thread-safe

        serviceProxy.obtenerHechosProxy()
            .subscribe(proxyList -> {
                hechosProxy.addAll(proxyList);
                hechos.addAll(proxyList); // agregás justo cuando llegan
                // acá podés disparar cualquier otra acción que necesites
            });*/

        if(paramsHechoInputDTO.getCategoria() != null){
            //NORMALIZO LA CATEGORIA DE FILTRO
            String categoriaFiltro = this.normalizador.normalizar(paramsHechoInputDTO.getCategoria());
            //FILTRO
            hechos = hechos.stream().filter(hecho ->  hecho.getCategoria().getTipo().equals(categoriaFiltro)).toList();
        }
        if (paramsHechoInputDTO.getFecha_reporte_desde() != null) {
            //CONVERTIR STRING A FECHA
            LocalDateTime fechaReporteDesde = LocalDateTime.parse(paramsHechoInputDTO.getFecha_reporte_desde());
            hechos = hechos.stream().filter(hecho -> hecho.getFechaDeCarga().isAfter(fechaReporteDesde)).toList();
        }
        if (paramsHechoInputDTO.getFecha_reporte_hasta() != null){
            LocalDateTime fechaReporteHasta = LocalDateTime.parse(paramsHechoInputDTO.getFecha_reporte_hasta());
            hechos = hechos.stream().filter(hecho -> hecho.getFechaDeCarga().isBefore(fechaReporteHasta)).toList();
        }
        if (paramsHechoInputDTO.getFecha_acontecimiento_desde()!= null){
            LocalDateTime fechaAcontecimientoDesde = LocalDateTime.parse(paramsHechoInputDTO.getFecha_acontecimiento_desde());
            hechos = hechos.stream().filter(hecho -> hecho.getFechaDelHecho().isAfter(fechaAcontecimientoDesde)).toList();
        }
        if (paramsHechoInputDTO.getFecha_acontecimiento_hasta()!= null){
            LocalDateTime fechaAcontecimientoHasta = LocalDateTime.parse(paramsHechoInputDTO.getFecha_acontecimiento_hasta());
            hechos = hechos.stream().filter(hecho -> hecho.getFechaDelHecho().isBefore(fechaAcontecimientoHasta)).toList();
        }
        if (paramsHechoInputDTO.getLon() != null && paramsHechoInputDTO.getLat() != null) {
            double lat = Double.parseDouble(paramsHechoInputDTO.getLat());
            double lon = Double.parseDouble(paramsHechoInputDTO.getLon());
            hechos = hechos.stream().filter(hecho -> this.haversine.estaDentroDelRadio
                    (lat, lon, hecho.getUbicacion().getLatitud(), hecho.getUbicacion().getLongitud(),10.0)).toList();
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
