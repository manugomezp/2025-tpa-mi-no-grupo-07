package org.ServicioEstadisticas.services.impl;

import org.ServicioEstadisticas.models.dtos.input.ColeccionInputDTO;
import org.ServicioEstadisticas.models.entities.Hecho;
import org.ServicioEstadisticas.models.entities.Provincia;
import org.ServicioEstadisticas.models.repository.IHechoRepository;
import org.ServicioEstadisticas.services.IGeoLocalizacionService;
import org.ServicioEstadisticas.services.IHechoService;

import java.util.List;

public class HechoService implements IHechoService {
    IGeoLocalizacionService localizacionService;
    IHechoRepository hechoRepository;


    @Override
    public void procesar_hechos(List<ColeccionInputDTO> colecciones) {
        hechoRepository.eliminar_todos();
        this.generar_hechos(colecciones);
    }

    @Override
    public void generar_hechos(List<ColeccionInputDTO> colecciones) {
        List<Hecho> hechos = colecciones.stream()
                .flatMap(coleccion -> generar_hecho(coleccion).stream())
                .toList();
        
        hechos.forEach(hecho -> hechoRepository.guardar(hecho));
    }



    private List<Hecho> generar_hecho(ColeccionInputDTO coleccionInputDTO) {
        String coleccion = coleccionInputDTO.getId();
        return coleccionInputDTO.getHechos().stream()
                .map(hecho -> {
                    String categoria = hecho.getCategoria();
                    String fechaDelHecho = hecho.getFechaDelHecho();
                    Provincia provincia = this.localizacionService.determinarProvincia(hecho.getLatitud(), hecho.getLongitud());
                    return new Hecho(coleccion, provincia, categoria, fechaDelHecho);
                })
                .toList();
    }


}
