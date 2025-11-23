package org.ServicioFrontEnd.services;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.dto.DomainDTO.ColeccionAdminDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.http.HttpMethod;


import java.util.List;

@Service
public class ColeccionService {

    private final WebClient coleccionWebClient;

    public ColeccionService(WebClient.Builder webClientBuilder) {
        this.coleccionWebClient = webClientBuilder.baseUrl("http://localhost:8001").build();
    }

    public Mono<List<ColeccionDTO>> obtenerColecciones() {
        return coleccionWebClient
                .get()
                .uri("http://localhost:8001/api/colecciones")
                .retrieve()
                .bodyToFlux(ColeccionDTO.class)
                .collectList();
    }

    public Mono<Void> crearColeccion(ColeccionAdminDTO coleccionAdminDTO){
        return coleccionWebClient
                .post()
                .uri("http://localhost:8001/api/admin/coleccion")
                .bodyValue(coleccionAdminDTO)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<ColeccionAdminDTO> obtenerColeccion(Long idColeccion){
        return coleccionWebClient
                .get()
                .uri("http://localhost:8001/coleccion/{idColeccion}", idColeccion)
                .retrieve()
                .bodyToMono(ColeccionAdminDTO.class);
    }
    
    public Mono<Void> eliminarColeccion(Long idColeccion){
        return coleccionWebClient
                .method(HttpMethod.DELETE)
                .uri("http://localhost:8001/coleccion/{idColeccion}", idColeccion)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<Void> editarColeccion(ColeccionAdminDTO coleccionDTO){
        return coleccionWebClient
                .method(HttpMethod.PATCH)
                .uri("http://localhost:8001/coleccion")
                .bodyValue(coleccionDTO)
                .retrieve()
                .bodyToMono(Void.class);
    }
    public Mono<Void> agregarFuente(Long idCol, Long idIntFuente){
        return coleccionWebClient
                .post()
                .uri("http://localhost:8001/colecciones/{idCol}/agregarFuente/{idIntFuente}", idCol, idIntFuente)
                .retrieve()
                .bodyToMono(Void.class);
    }
    public Mono<Void> eliminarFuente(Long idCol, Long idIntFuente){
        return coleccionWebClient
                .post()
                .uri("http://localhost:8001/colecciones/{idCol}/eliminarFuente/{idIntFuente}", idCol, idIntFuente)
                .retrieve()
                .bodyToMono(Void.class);
    }
    public Mono<Void> cambiarConsenso(Long idCol, String algo_consenso){
        return coleccionWebClient
                .post()
                .uri("http://localhost:8001/colecciones/{identificador}/cambiarConsenso/{algo_consenso}", idCol, algo_consenso)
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
