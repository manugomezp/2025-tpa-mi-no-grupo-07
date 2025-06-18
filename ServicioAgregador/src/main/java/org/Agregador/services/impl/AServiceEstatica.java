package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.EstaticoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.Coleccion.TipoOrigen;
import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class AServiceEstatica {

    @Autowired
    public IHechoRepository hechoRepository;
    @Autowired
    public ICategoriaRepository categoriaRepository;
    private WebClient estaticaWebClient;

    public AServiceEstatica(WebClient.Builder webClientBuilder) {
        // Por supuesto que no vamos a usar el url dummyJson, eso lo vemos más adelante.
        this.estaticaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
       // this.dinamicaWebClient = webClientBuilder.baseUrl("https://dummyjson.com").build();
    }
    public Mono<List<HechoInputDTO>> getHechosEstatica() {
        return estaticaWebClient
                .get()
                .uri("/hechos")
                .retrieve()
                .bodyToMono(EstaticoJsonHechosResponseDTO.class)
                .map(EstaticoJsonHechosResponseDTO::getHechos);
    }


}
