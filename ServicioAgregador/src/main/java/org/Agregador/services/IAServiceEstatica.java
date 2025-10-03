package org.Agregador.services;

import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.output.RutaFuenteODTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IAServiceEstatica {

     Mono<List<HechoEstaticoDTO>> obtenerHechosEstatica();
     Mono<Void> enviarFuentes(List<RutaFuenteODTO> rutas);
     Mono<Void> bajaFuente(String ruta);
    Mono<Void> eliminarHecho(Long id);

}
