package org.ServicioEstadisticas.controllers;

import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;
@RestController
@RequestMapping("/api/estadisticas")
@CrossOrigin(origins = "http://localhost:8050")
public class EstadisticaController {
    IEstadisticaService estadisticaService;
    @GetMapping("/provincia-mas-hechos/{coleccionId}")
    public ProvinciaDTO obtenerProvinciaConMasHechos(Long coleccionId){
        return this.estadisticaService.obtenerProvinciaConMasHechos(coleccionId);
    }
    @GetMapping("/categoria-mas-hechos")
    public ProvinciaDTO obtenerCategoriaConMasHechos(){
        return this.estadisticaService.obtenerCategoriaConMasHechos();
    }
}


