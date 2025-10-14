package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.ColeccionInputDTO;
import org.ServicioFrontEnd.services.ColeccionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/coleccion")
@RequiredArgsConstructor
public class ColeccionController {

    private final ColeccionService coleccionService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') and hasAuthority('CREAR_COLECCION')")
    public String crearColeccion(@RequestBody ColeccionInputDTO coleccionInputDTO, RedirectAttributes redirectAttributes) {
        coleccionService.crearColeccion(coleccionInputDTO).block();
        redirectAttributes.addFlashAttribute("mensaje", "Colección creada exitosamente");
        return "redirect:/colecciones";
    }
}