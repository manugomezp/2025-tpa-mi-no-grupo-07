package org.ServicioEstadisticas.controllers;

import org.ServicioEstadisticas.services.IEstadisticaService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public Mono<List<HechoDinamicoDT>> pedirHechos() {
        return aServiceDinamica.obtenerHechosDinamica();
    }
}