package org.Agregador.controllers;

import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.impl.AServiceEstatica;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8005")
public class EstaticaController{
    private final IAServiceEstatica aServiceEstatica;

    public EstaticaController(IAServiceEstatica aServiceEstatica){
        this.aServiceEstatica = aServiceEstatica;
    }
//    @GetMapping("/hechos/estatica")
//    public Mono<List<HechoInputDTO>> pedirHechos() {
//        return aServiceEstatica.obtenerHechosEstatica();
//    }
        @GetMapping("/hechos/estatica")
    public Mono<List<HechoEstaticoDTO>> pedirHechos() {
        return aServiceEstatica.obtenerHechosEstatica();
    }

}
