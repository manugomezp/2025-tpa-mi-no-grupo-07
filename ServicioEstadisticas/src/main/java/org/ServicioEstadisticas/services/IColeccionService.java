package org.ServicioEstadisticas.services;

import org.ServicioEstadisticas.models.dtos.input.ColeccionInputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IColeccionService {
    void procesarColecciones();
    Mono<List<ColeccionInputDTO>> obtenerColecciones();
}
