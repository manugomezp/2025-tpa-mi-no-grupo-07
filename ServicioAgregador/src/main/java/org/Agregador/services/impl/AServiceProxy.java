package org.Agregador.services.impl;

import org.Agregador.models.dtos.input.EstaticoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.input.ProxyInputDTO;
import org.Agregador.models.dtos.input.ProxyJsonHechosResponseDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.Coleccion.TipoOrigen;
import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.impl.CategoriaRepository;
import org.Agregador.models.repository.impl.FuenteRepository;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.IAServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service
public class AServiceProxy implements IAServiceProxy {

    @Autowired
    private CategoriaRepository categotriaRepository;

    @Autowired
    private FuenteRepository fuenteRepository;
    private WebClient proxyWebClient;

    public AServiceProxy(WebClient.Builder webClientBuilder) {
        this.proxyWebClient = webClientBuilder.baseUrl("https://localhost:8082").build();
    }

    @Override
    public Mono<List<Hecho>> obtenerHechosProxy() {
        return proxyWebClient
            .get()
            .uri("/hechos")
            .retrieve()
            .bodyToMono(ProxyJsonHechosResponseDTO.class)
            .flatMapMany(dto -> Flux.fromIterable(dto.getHechos())) // de Mono<List<DTO>> a Flux<DTO>
            .map(this::DTOtoHecho) // convierte cada DTO a Hecho
            .collectList(); // vuelve a Mono<List<Hecho>>
    }

    private Hecho DTOtoHecho(ProxyInputDTO hechoDTO) {
        Hecho hecho = new Hecho(
            hechoDTO.getTitulo(),
            hechoDTO.getDescripcion(),
            categotriaRepository.buscarTipo(hechoDTO.getCategoria()),
            new Ubicacion(hechoDTO.getLatitud(), hechoDTO.getLongitud()),
            TipoOrigen.CARGA_DATASET,
            LocalDateTime.parse(hechoDTO.getFechaDelHecho(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            LocalDateTime.parse(hechoDTO.getCreated_at(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            LocalDateTime.parse(hechoDTO.getUpdated_at(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            // TODO: no se como conseguir la fuente
            new Fuente(TipoFuente.PROXY)
        );
        return hecho;
    }
}

