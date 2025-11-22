package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.dto.DomainDTO.FuenteDTO;
import org.ServicioFrontEnd.dto.DomainDTO.ColeccionAdminDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.http.HttpMethod;


import java.util.List;

@Service
public class FuenteService {

    private final WebClient fuenteWebClient;

    public FuenteService(WebClient.Builder webClientBuilder) {
        this.fuenteWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }

    public Mono<List<FuenteDTO>> obtenerFuentes() {
        return fuenteWebClient
                .get()
                .uri("http://localhost:8001/fuentes")
                .retrieve()
                .bodyToFlux(FuenteDTO.class)
                .collectList();
    }

    public Mono<Void> cargarFuentes(FuenteDTO fuenteDTO){
        return fuenteWebClient
                .post()
                .uri("http://localhost:8001/fuentes")
                .bodyValue(fuenteDTO)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<Void> eliminarFuente(Long idFuente){
        return fuenteWebClient
                .method(HttpMethod.DELETE)
                .uri("http://localhost:8001/fuentes/{idColeccion}", idFuente)
                .retrieve()
                .bodyToMono(Void.class);
    }

//        //DEEPSEEK
//    public Mono<ColeccionAdminDTO> obtenerColeccionAdminPorId(Long id) {
//        return coleccionWebClient
//                .get()
//                .uri("/admin/colecciones/{id}", id)
//                .retrieve()
//                .bodyToMono(ColeccionAdminDTO.class);
//    }
//
//    /*
//    public Mono<ColeccionAdminDTO> actualizarColeccionAdmin(ColeccionAdminDTO coleccionDTO) {
//        return coleccionWebClient
//                .put()
//                .uri("/admin/colecciones/{id}", coleccionDTO.getId())
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(coleccionDTO)
//                .retrieve()
//                .bodyToMono(ColeccionAdminDTO.class);
//    }
//    */




}
