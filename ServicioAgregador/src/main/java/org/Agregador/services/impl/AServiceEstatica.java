package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.EstaticoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.services.IAServiceEstatica;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;


@Service
public class AServiceEstatica implements IAServiceEstatica {

    private final WebClient estaticaWebClient;

    public AServiceEstatica(WebClient.Builder webClientBuilder){
        System.out.println(">>> Spring está creando AServiceEstatica con WebClientBuilder: " + webClientBuilder);
        this.estaticaWebClient = webClientBuilder.baseUrl("http://localhost:8020").build();
    }

//    @Override
//    public Mono<List<HechoEstaticoDTO>> obtenerHechosEstatica() {
//        return estaticaWebClient
//                .get()
//                .uri("http://localhost:8020/hechos/estatica")
//                .retrieve()
//                .bodyToMono(EstaticoJsonHechosResponseDTO.class)
//                .map(EstaticoJsonHechosResponseDTO::getHechos);
//    }

    @Override
    public Mono<List<HechoEstaticoDTO>> obtenerHechosEstatica() {
        return estaticaWebClient
                .get()
                .uri("http://localhost:8020/hechos/estatica")
                .retrieve()
                .bodyToFlux(HechoEstaticoDTO.class)
                .doOnNext(dto -> System.out.println("Recibido: " + dto.getId()))
                .collectList();
    }


    @Override
    public List<HechoOutputDTO> buscarHechos() {
        return null;
    }

    @Override
    public HechoOutputDTO buscarHechoPorID(Long hecho_id) {
        return null;
    }


}
