package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.dto.DomainDTO.ColeccionInputDTO;
import org.ServicioFrontEnd.services.ColeccionService;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.beans.factory.annotation.Autowired;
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



    @PostMapping
    @PreAuthorize("hasRole('ADMIN') and hasAuthority('CREAR_COLECCION')")
    public String crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO, RedirectAttributes redirectAttributes) {
        coleccionService.crearColeccion(coleccionInputDTO).block();
        redirectAttributes.addFlashAttribute("mensaje", "Colección creada exitosamente");
        return "redirect:/colecciones";
    }


    @GetMapping("/navegar-colecciones")
    public String showMainPage() {
        // Return the main page template (templates/compartidas/NavegarColecciones.html)
        return "compartidas/NavegarColecciones";
    }

    @GetMapping("/obtener-colecciones")
    public String fetchCollections(Model model){
        List<ColeccionDTO> colecciones = coleccionService.obtenerColecciones()
                .onErrorReturn(Collections.emptyList()) // Si hay algún error devuelve la lista vacía
                .block();
        model.addAttribute("colecciones", colecciones);
        return "colecciones/lista";
    }
}