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

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    HechoService hechoService;



    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }

    // Navegar hechos
    @GetMapping("/navegar-hechos")
    public String navegarHechos(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                null,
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
        return "compartidas/NavegarHechos";
    }



    // Navegar hechos de una colección específica
    @GetMapping("/coleccion/{coleccionId}")
    public String navegarHechosColeccion(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav, // CURADA o IRRESTRICTA
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                modoNav, // modoNavegacion: CURADA o IRRESTRICTA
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
        model.addAttribute("modoNav", modoNav);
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
    @GetMapping("/coleccion/{coleccionId}/mapa")
    public String showHechosColeccionMapa(
            @PathVariable Long coleccionId,
            @RequestParam(defaultValue = "IRRESTRICTA") String modoNav, // CURADA o IRRESTRICTA
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaAcontecimientoDesde,
            @RequestParam(required = false) String fechaAcontecimientoHasta,
            Model model) {

        Mono<List<HechoDTO>> hechos = hechoService.obtenerHechosDeColeccion(
                coleccionId,
                modoNav, // modoNavegacion: CURADA o IRRESTRICTA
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
        model.addAttribute("modoNav", modoNav);
        return "compartidas/HechosEnMapa";
    }



    // Visualizar detalle de un hecho
    @GetMapping("/{idHecho}")
    public String visualizarDetalleHecho(@PathVariable Long idHecho, Model model) {
        Mono<HechoDTO> hechoMono = hechoService.obtenerDetalleHecho(idHecho);
        HechoDTO hecho = hechoMono.block();
        model.addAttribute("hecho", hecho);
        return "compartidas/HechoDetallado";
    }




    @GetMapping("/nuevo")
    // @PreAuthorize("hasAnyRole('CONTRIBUYENTE')") los hechos los pueden subir tmb visualizadores
    public String mostrarFormulario() {
        return "compartidas/SubirHecho";
    }

    @PostMapping
    // @PreAuthorize("hasAnyRole('CONTRIBUYENTE')") los hechos los pueden subir tmb visualizadores
    public String crearHecho(@ModelAttribute HechoDTO hechoDTO,
                             RedirectAttributes redirectAttributes) {
        try {
            hechoService.crearHecho(hechoDTO).block();
            redirectAttributes.addFlashAttribute("success", "Hecho creado exitosamente");
            return "redirect:/hechos/navegar-hechos";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/hechos/nuevo";
        }
    }

    
    // TODO carga de CSVs
}