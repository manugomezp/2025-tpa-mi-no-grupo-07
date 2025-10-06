package org.Agregador.services.impl;


import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.output.RutaFuenteODTO;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.services.IAServiceEstatica;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;


@Service
public class AServiceEstatica implements IAServiceEstatica {

    private final WebClient estaticaWebClient;
    IFuenteRepository fuenteRepository;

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
             //   .doOnNext(dto -> System.out.println("Recibido: " + dto.getId()))
                .collectList();
    }

    @Override
    public Mono<Void> enviarFuentes(List<RutaFuenteODTO> nombres_fuentes) {
        return estaticaWebClient
                .post()
                .uri("http://localhost:8020/fuentes")
                .bodyValue(nombres_fuentes)
                .retrieve()
                .bodyToFlux(Long.class)
                .collectList()
                .flatMap(listaDeIds ->asignarIdExterno(listaDeIds, nombres_fuentes));
    }


    private Mono<Void> asignarIdExterno(List<Long> ids, List<RutaFuenteODTO> nombres) {
        System.out.println("IDs recibidos: " + ids);
        return Flux.fromIterable(ids)
                .flatMap(id -> Mono.fromRunnable(() -> guardarPorIdExterno(id, nombres.get(ids.indexOf(id)))))
                .then(); // devuelve Mono<Void>
    }

    public void guardarPorIdExterno(Long id, RutaFuenteODTO  nombre) {
       Fuente fuente = fuenteRepository.findByRuta(nombre.getRuta()).orElse(null);
       if(fuente != null){
           fuente.setIdExterno(id);
           fuenteRepository.save(fuente);
       }
    }

    @Override
    public Mono<Void> bajaFuente(String ruta) {
        return estaticaWebClient
                .method(HttpMethod.DELETE)
                .uri("http://localhost:8020/fuente")
                .bodyValue(ruta)
                .retrieve()
                .bodyToMono(Void.class);
    }

    @Override
    public Mono<Void> eliminarHecho(Long id) {
        return estaticaWebClient
                .method(HttpMethod.DELETE)
                .uri("http://localhost:8020/hecho")
                .bodyValue(id)
                .retrieve()
                .bodyToMono(Void.class);
    }

}
