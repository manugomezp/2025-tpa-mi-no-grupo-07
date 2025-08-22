package org.Agregador.controllers;

import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.services.IAServiceDinamica;
import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8004")
public class DinamicaController{
    private final IAServiceDinamica aServiceDinamica;

    public DinamicaController(IAServiceDinamica aServiceDinamica){
        this.aServiceDinamica = aServiceDinamica;
    }
    @GetMapping("/hechos/dinamica")
    public Mono<List<HechoInputDTO>> pedirHechos() {
        return aServiceDinamica.obtenerHechosDinamica();
    }
}
