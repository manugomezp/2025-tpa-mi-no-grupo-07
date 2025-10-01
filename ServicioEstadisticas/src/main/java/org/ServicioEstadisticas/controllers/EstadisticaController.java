package org.ServicioEstadisticas.controllers;

import org.ServicioEstadisticas.models.dtos.output.CategoriaDTO;
import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    IEstadisticaService estadisticaService;
    @GetMapping("/provincia-mas-hechos/{coleccionId}")
    public ProvinciaDTO obtenerProvinciaConMasHechosPorColeccion(Long coleccionId){
        return this.estadisticaService.obtenerProvinciaConMasHechos(coleccionId);
    }
    @GetMapping("/categoria-mas-hechos")
    public CategoriaDTO obtenerCategoriaConMasHechos(){
        return this.estadisticaService.obtenerCategoriaConMasHechos();
    }

    @GetMapping("/provincia-mas-hechos/{categoria}")
    public ProvinciaDTO obtenerProvinciaConMasHechosPorCategoria(String categoria){
        return  this.estadisticaService.obtenerProvinciaConMasHechosPorCategoria(categoria);
    }

    @GetMapping("/horario-mas-hechos/{categoria}")
    public Integer obtenerHoraConMasHechosPorCategoria(String categoria){
        return this.estadisticaService.obtenerHoraConMasHechosPorCategoria(categoria);
    }
    // TODO UNICO ENDPOINT
    // Clase ESTADISTICA/s

}

