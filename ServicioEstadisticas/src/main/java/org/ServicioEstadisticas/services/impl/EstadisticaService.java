package org.ServicioEstadisticas.services.impl;


import org.ServicioEstadisticas.models.dtos.output.EstadisticasDTO;
import org.ServicioEstadisticas.models.repository.IHechoRepository;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EstadisticaService implements IEstadisticaService {
    @Autowired
    IHechoRepository hechoRepository;

    @Override
    public EstadisticasDTO obtenerEstadisticas(String coleccion, String categoria) {

       String provinciaMayorColeccion = obtenerProvinciaConMasHechos(coleccion);
        String provinciaMayorCategoria = obtenerProvinciaConMasHechosPorCategoria(categoria);
        Integer horaMayorCategoria = obtenerHoraConMasHechosPorCategoria(categoria);

        return EstadisticasDTO.builder()
                .provinciaMayorHechosColeccion(provinciaMayorColeccion)
                .categoriaMayorHechos(categoria)
                .provinciaMayorHechosCategoria(provinciaMayorCategoria)
                .horaMayorHechosCategoria(horaMayorCategoria)
                .solicitudesEliminacionSpam(null)
                .build();
    }

    @Override
    public String obtenerProvinciaConMasHechos(String coleccion) {
        return hechoRepository.obtenerProvinciaConMasHechos(coleccion);
    }
    @Override
    public String obtenerCategoriaConMasHechos(){
        return hechoRepository.obtenerCategoriaConMasHechos();
    }
    @Override
    public String obtenerProvinciaConMasHechosPorCategoria(String categoria){
        return hechoRepository.obtenerProvinciaConMasHechosPorCategoria(categoria);
    }

    @Override
    public Integer obtenerHoraConMasHechosPorCategoria(String categoria){
         return hechoRepository.obtenerHoraConMasHechosPorCategoria(categoria);
    }

}
