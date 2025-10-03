package org.ServicioEstadisticas.services.impl;


import org.ServicioEstadisticas.models.dtos.output.CategoriaDTO;
import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IHechoRepository;
import org.ServicioEstadisticas.models.repository.IProvinciaRepository;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.ServicioEstadisticas.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EstadisticaService implements IEstadisticaService {
    @Autowired
    IHechoRepository hechoRepository;
    @Autowired
    IProvinciaRepository provinciaRepository;

    @Override
    public ProvinciaDTO obtenerProvinciaConMasHechos(Long coleccionID) {
        Provincia provincia = hechoRepository.obtenerProvinciaConMasHechos(coleccionID);
        return new ProvinciaDTO(provincia.getNombre());
    }
    @Override
    public CategoriaDTO obtenerCategoriaConMasHechos(){
        String categoria = hechoRepository.obtenerCategoriaConMasHechos();
        return new CategoriaDTO(categoria);
    }
    @Override
    public ProvinciaDTO obtenerProvinciaConMasHechosPorCategoria(String categoria){
        Provincia provincia = hechoRepository.obtenerProvinciaConMasHechosPorCategoria(categoria);
        return new ProvinciaDTO(provincia.getNombre());
    }

    @Override
    public Integer obtenerHoraConMasHechosPorCategoria(String categoria){
         return hechoRepository.obtenerHoraConMasHechosPorCategoria(categoria);
    }

}
