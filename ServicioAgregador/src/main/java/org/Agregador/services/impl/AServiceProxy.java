package org.Agregador.services.impl;


import org.Agregador.models.dtos.ContenidoMultimediaDTO;
import org.Agregador.models.dtos.input.ProxyInputDTO;
import org.Agregador.models.dtos.input.ProxyJsonHechosResponseDTO;
import org.Agregador.models.entities.Coleccion.*;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IFuenteRepository;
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
    private ICategoriaRepository categotriaRepository;
    private IFuenteRepository fuenteRepository;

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
        Fuente fuente;
        if(!fuenteRepository.existe(hechoDTO.getRuta())) {
            fuente = new Fuente(TipoFuente.PROXY, hechoDTO.getRuta());
            fuenteRepository.guardar(fuente);
        }
        else
            fuente = fuenteRepository.obtenerFuentePorRuta(hechoDTO.getRuta());


        return new Hecho(
            hechoDTO.getTitulo(),
            hechoDTO.getDescripcion(),
            categotriaRepository.buscarTipo(hechoDTO.getCategoria()),
            new Ubicacion(hechoDTO.getLatitud(),hechoDTO.getLongitud()),
            TipoOrigen.CARGA_DATASET,
            LocalDateTime.parse(hechoDTO.getFechaDelHecho(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            LocalDateTime.parse(hechoDTO.getCreated_at(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            LocalDateTime.parse(hechoDTO.getUpdated_at(), DateTimeFormatter.ISO_OFFSET_DATE_TIME),
            fuente
                //hechoDTO.getContenidoMultimedia().stream().map(this::mapperContenidoMultimedia).toList()
        // TODO Falta terminar.
        );

    }

    public ContenidoMultimedia mapperContenidoMultimedia (ContenidoMultimediaDTO dto){
        ContenidoMultimedia contenidoMultimedia= new ContenidoMultimedia();

        contenidoMultimedia.setRuta(dto.getRuta());
        TipoMultimedia tipo = TipoMultimedia.valueOf(dto.getTipo().toUpperCase());
        contenidoMultimedia.setTipo(tipo);

        return contenidoMultimedia;
    }
}

