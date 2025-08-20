package org.Agregador.controllers;

import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.services.IAServiceProxy;
import org.Agregador.services.impl.AServiceEstatica;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8006")
public class ProxyController{
    private final IAServiceProxy aServiceProxy;
    public ProxyController(IAServiceProxy serviceProxy){
        this.aServiceProxy = serviceProxy;
    }
    @PostMapping("/hechos/proxy")
    public Mono<List<Hecho>> pedirHechos(@RequestBody QueryParamsHechoInputDTO queryParamsHechoInputDTO) {
        return aServiceProxy.obtenerHechosProxy(queryParamsHechoInputDTO);

    }



}
