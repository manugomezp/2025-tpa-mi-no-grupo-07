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
    @Autowired
    IProvinciaRepository provinciaRepository;

    @Override
    public EstadisticasDTO obtenerEstadisticas() {
        String provinciaMayorColeccion = null;
        try {
            ProvinciaDTO provinciaDTO = obtenerProvinciaConMasHechos(null);
            provinciaMayorColeccion = provinciaDTO != null ? provinciaDTO.getProvincia() : null;
        } catch (Exception e) {
            provinciaMayorColeccion = null;
        }

        CategoriaDTO categoriaDTO = obtenerCategoriaConMasHechos();
        String categoriaMayor = categoriaDTO != null ? categoriaDTO.getNombre() : null;

        ProvinciaDTO provinciaCategoriaDTO = obtenerProvinciaConMasHechosPorCategoria(categoriaMayor);
        String provinciaMayorCategoria = provinciaCategoriaDTO != null ? provinciaCategoriaDTO.getProvincia() : null;

        Integer horaMayorCategoria = obtenerHoraConMasHechosPorCategoria(categoriaMayor);

        return EstadisticasDTO.builder()
                .provinciaMayorHechosColeccion(provinciaMayorColeccion)
                .categoriaMayorHechos(categoriaMayor)
                .provinciaMayorHechosCategoria(provinciaMayorCategoria)
                .horaMayorHechosCategoria(horaMayorCategoria)
                .solicitudesEliminacionSpam(null)
                .build();
    }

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
