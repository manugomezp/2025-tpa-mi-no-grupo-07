package org.Agregador.services.impl;

import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.ContenidoMultimediaDTO;
import org.Agregador.models.dtos.output.ColeccionHechosDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;


@Service
public class AServiceEstadisticas {

    IHechoRepository hechoRepository;
    IColeccionesRepository coleccionesRepository;

    public AServiceEstadisticas(IHechoRepository hechoRepository,  IColeccionesRepository coleccionesRepository){
        this.hechoRepository = hechoRepository;
        this.coleccionesRepository = coleccionesRepository;
    }

    public List<ColeccionHechosDTO> devolerColeccionesConHechos(){
        return coleccionesRepository.findAll().stream().map(this::ColeccionToDTO).toList();
    }

    public ColeccionHechosDTO ColeccionToDTO(Coleccion coleccion){
        Long id =  coleccion.getId();
        String titulo = coleccion.getTitulo();
        String descripcion = coleccion.getDescripcion();
        String criterio = coleccion.getCriterioDePertenencia().toString();

        List<HechoOutputDTO> hechos = coleccion.getHechos().stream().map(this::hechoToDTO).toList();

        return new ColeccionHechosDTO(id, hechos, titulo, descripcion, criterio);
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

}
