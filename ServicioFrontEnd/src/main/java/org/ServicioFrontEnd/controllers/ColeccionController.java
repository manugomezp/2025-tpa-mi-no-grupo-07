package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.dto.DomainDTO.ColeccionAdminDTO;
import org.ServicioFrontEnd.dto.DomainDTO.CriterioDTO;
import org.ServicioFrontEnd.dto.DomainDTO.FuenteDTO;
import org.ServicioFrontEnd.services.AuxService;
import org.ServicioFrontEnd.services.ColeccionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/coleccion")
@RequiredArgsConstructor
public class ColeccionController {


    ColeccionService coleccionService;
    AuxService auxService;



    @PostMapping
    @PreAuthorize("hasRole('ADMIN') and hasAuthority('CREAR_COLECCION')")
    public String crearColeccion(@RequestBody ColeccionAdminDTO coleccionAdminDTO, RedirectAttributes redirectAttributes) {
        coleccionService.crearColeccion(coleccionAdminDTO).block();
        redirectAttributes.addFlashAttribute("mensaje", "Colección creada exitosamente");
        return "redirect:/colecciones";
    }


    @GetMapping("/obtener-colecciones")
    public String fetchCollections(Model model){
        List<ColeccionDTO> colecciones = coleccionService.obtenerColecciones()
                .onErrorReturn(Collections.emptyList()) // Si hay algún error devuelve la lista vacía
                .block();
        model.addAttribute("colecciones", colecciones);
        return "compartidas/NavegarColecciones";
    }

    @GetMapping("/obtener-coleccion/{id}")
    public String obtenerColeccion(@PathVariable Long id, Model model){
        ColeccionAdminDTO coleccion = coleccionService.obtenerColeccion(id).block();

        // Obtener datos dinámicos
        List<String> consensos = List.of("MAYORIA_SIMPLE", "MULTIPLES_MENCIONES", "MAYORIA_ABSOLUTA");
        List<FuenteDTO> fuentes = auxService.obtenerFuentes().block();
        List<CriterioDTO> criterios = auxService.obtenerCriterios().block();

        model.addAttribute("coleccion", coleccion);
        model.addAttribute("consenso", consensos);
        model.addAttribute("fuentes", fuentes);
        model.addAttribute("criterios", criterios);

        return "compartidas/obtenerColeccion";
    }

    @PatchMapping("/editar-coleccion/{id}")
    public String editarColeccion(@PathVariable Long id,
                                  @ModelAttribute ColeccionAdminDTO coleccionAdminDTO,
                                  RedirectAttributes redirectAttributes) {
        try {
            coleccionAdminDTO.setId(id);
            coleccionService.editarColeccion(coleccionAdminDTO).block();
            redirectAttributes.addFlashAttribute("success", "Colección actualizada exitosamente");
            return "redirect:/visualizador/navegar-colecciones";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar: " + e.getMessage());
            return "redirect:/admin/colecciones/editar-coleccion/" + id;
        }
    }


    @DeleteMapping("/eliminar-coleccion/{id}")
    public String eliminarColeccion(@PathVariable Long id){
        coleccionService.eliminarColeccion(id).block();
        return "compartidas/EliminarColeccion";
    }






    // editar y eliminar coleccion
    // configurar fuentes asociadas a una colección
    // configurar algoritmo de consenso
    //
}