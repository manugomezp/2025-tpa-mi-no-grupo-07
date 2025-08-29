package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.output.RutaFuenteODTO;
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
    public Mono<Void> enviarFuentes(List<RutaFuenteODTO> rutas) {
        return estaticaWebClient
                .post()
                .uri("http://localhost:8020/cargarFuentes")
                .bodyValue(rutas)
                .retrieve()
                .bodyToMono(Void.class);
    }

}
