package org.Agregador.services.impl;


import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.dtos.output.ColeccionesResponseDTO;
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

import java.util.List;


@Service
public class ColeccionService implements IColeccionService {
    @Autowired
    private IColeccionesRepository coleccionesRepository;
    @Autowired
    private ICriterioDePertenenciaRepository criterioDePertenenciaRepository;
    @Autowired
    private IHechoRepository hechoRepository;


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



}
