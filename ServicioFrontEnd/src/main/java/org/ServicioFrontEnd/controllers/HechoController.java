package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    HechoService hechoService;
    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUYENTE')")
    public String crearHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        //TODO
        return null;
    }

    @GetMapping
    public String obtenerTodosLosHechos(Model model) {
        //TODO
        return null;
    }

    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }


    // Navegar hechos de una colección específica
    @GetMapping("/navegar-hechos-coleccion")
    public String navegarHechosColeccion(
            @RequestParam Long coleccionId,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                "lista", // modoNavegacion
                categoria,
                null, // fechaReporteDesde
                null, // fechaReporteHasta
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null, // latitud
                null  // longitud
        );
        model.addAttribute("hechos", hechos.block());
        model.addAttribute("coleccionId", coleccionId);
        return "compartidas/NavegarHechos";
    }

    // Ver hechos en mapa (todos)
    @GetMapping("/hechos-en-mapa")
    public String showHechosEnMapa(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model){

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechos(
                categoria,
                null, // fechaReporteDesde
                null, // fechaReporteHasta
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null, // latitud
                null  // longitud
        );
        model.addAttribute("hechos", hechos.block());
        return "compartidas/HechosEnMapa";
    }


    // Ver hechos de colección en mapa
    @GetMapping("/hechos-coleccion-mapa")
    public String showHechosColeccionMapa(
            @RequestParam Long coleccionId,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                "mapa", // modoNavegacion
                categoria,
                null, // fechaReporteDesde
                null, // fechaReporteHasta
                fechaAcontecimientoDesde,
                fechaAcontecimientoHasta,
                null, // latitud
                null  // longitud
        );
        model.addAttribute("hechos", hechos.block());
        model.addAttribute("coleccionId", coleccionId);
        return "compartidas/HechosEnMapa";
    }
}