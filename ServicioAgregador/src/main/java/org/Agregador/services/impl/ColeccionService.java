package org.Agregador.services.impl;


import org.Agregador.services.IColeccionService;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.ICriterioDePertenenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
        List<Long> hechosId = coleccionInputDTO.getHechosId();
        Long criterioId = coleccionInputDTO.getCriterioDePertenenciaId();
        CriterioDePertenencia criterio = criterioDePertenenciaRepository.buscarID(criterioId);

        Coleccion coleccion = new Coleccion(titulo, descrip, hechosId, criterio);
        return coleccion;
    }
}
