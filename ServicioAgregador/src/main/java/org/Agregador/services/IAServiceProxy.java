package org.Agregador.services;

import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.RutaFuenteODTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import reactor.core.publisher.Mono;
import java.util.List;

public interface IAServiceProxy {

    Mono<List<Hecho>> obtenerHechosProxy(QueryParamsHechoInputDTO queryParamsHechoInputDTO);
    Mono<Void> enviarFuentes(List<RutaFuenteODTO> rutas);
    Mono<Void> bajaFuente(String ruta);
    Mono<Void> eliminarHecho(Long id);
}
