package org.ServicioEstadisticas.controllers;

import org.ServicioEstadisticas.models.dtos.output.CategoriaDTO;
import org.ServicioEstadisticas.models.dtos.output.ProvinciaDTO;
import org.ServicioEstadisticas.services.ICsvExportService;
import org.ServicioEstadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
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

    @Autowired
    private ICsvExportService csvExportService;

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
    @GetMapping(value = "/hechos.csv", produces = "text/csv")
    public ResponseEntity<byte[]> exportarHechosCsv() {
        byte[] csv = csvExportService.exportarHechosCsv();

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=hechos.csv")
            .header(HttpHeaders.CONTENT_TYPE, "text/csv; charset=UTF-8")
            .body(csv);
    }

}

