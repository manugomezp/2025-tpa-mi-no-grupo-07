package org.Agregador.services.impl;


import org.Agregador.helpers.HaversineUtil;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.dtos.output.ColeccionesResponseDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IColeccionService;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.ICriterioDePertenenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service
public class ColeccionService implements IColeccionService {
    @Autowired
    private IColeccionesRepository coleccionesRepository;
    @Autowired
    private ICriterioDePertenenciaRepository criterioDePertenenciaRepository;
    @Autowired
    private IHechoRepository hechoRepository;
    @Autowired
    public NormalizadorStrings normalizador;
    @Autowired
    public HaversineUtil haversine;

    @Override
    public void crearColeccion(ColeccionInputDTO coleccionInputDTO){
        List<Hecho> hechos = this.hechoRepository.buscarATodos();
        Coleccion coleccion = this.dtoToColeccion(coleccionInputDTO);
        coleccion.agregarHechos(hechos);
        coleccionesRepository.guardar(coleccion);
    }

    private Coleccion dtoToColeccion(ColeccionInputDTO coleccionInputDTO) {
        String titulo = coleccionInputDTO.getTitulo();
        String descrip = coleccionInputDTO.getDescripcion();
        Long criterioId = coleccionInputDTO.getCriterioDePertenenciaId();
        CriterioDePertenencia criterio = criterioDePertenenciaRepository.buscarID(criterioId);

        Coleccion coleccion = new Coleccion(titulo, descrip, criterio);
        // La lógica sería que la petición de crear colección con hechos llegue
        // con los ids de los hechos y luego acá se buscan los hechos completos.
        // El objetivo es simplificar el DTO.
        coleccion.agregarHechos(hechoRepository.devuelveHechos(coleccionInputDTO.getHechosId()));

        return coleccion;
    }

    @Override
    public List<ColeccionOutputDTO> devuelveColeccionesDisponibles(){
        return coleccionesRepository.buscarATodos().stream().map(this::coleccionToDTO).toList();
    }

    public ColeccionOutputDTO coleccionToDTO(Coleccion coleccion){
        // TODO
        return new ColeccionOutputDTO();
    }

    @Override
    public List<HechoOutputDTO> filtrarHechosDeColeccion(Long idColeccion, QueryParamsHechoInputDTO paramsHechoInputDTO){
        Coleccion coleccion = coleccionesRepository.buscarID(idColeccion);
        List<Hecho> hechos = coleccion.getHechos();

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
                    (lat, lon, hecho.getUbicacion().getLatitud(), hecho.getUbicacion().getLongitud())).toList();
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
