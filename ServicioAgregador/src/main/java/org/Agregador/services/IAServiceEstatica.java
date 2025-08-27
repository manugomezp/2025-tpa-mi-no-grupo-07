package org.Agregador.services;

import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IAServiceEstatica {

    public Mono<List<HechoEstaticoDTO>> obtenerHechosEstatica();
}
