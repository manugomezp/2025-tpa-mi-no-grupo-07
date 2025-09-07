package org.ServicioEstadisticas.services.impl;


import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IHechoRepository;
import org.ServicioEstadisticas.models.repository.IProvinciaRepository;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.ServicioEstadisticas.services.IHechoService;


public class EstadisticaService implements IEstadisticaService {
    IHechoRepository hechoRepository;
    IProvinciaRepository provinciaRepository;

    @Override
    public ProvinciaDTO obtenerProvinciaConMasHechos(Long coleccionID) {
        Provincia provincia = hechoRepository.obtenerProvinciaConMasHechos(coleccionID);
        ProvinciaDTO provinciaDTO = new ProvinciaDTO(provincia.getNombre());

        return provinciaDTO;
    }
    @Override
    public obtenerCategoriaConMasHechos(){
        return hechoRepository.obtenerCategoriaConMasHechos();
    }

}
