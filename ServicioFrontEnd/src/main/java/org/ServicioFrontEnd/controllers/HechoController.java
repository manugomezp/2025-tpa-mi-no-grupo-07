package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/hechos")
@RequiredArgsConstructor
public class HechoController {

    HechoService hechoService;
    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUYENTE')")
    public String crearHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {

        return null;
    }

    @GetMapping
    public String obtenerTodosLosHechos(Model model) {

        return null;
    }

    @PutMapping
    public String editarHecho(@RequestBody HechoDTO hechoDTO, RedirectAttributes redirectAttributes) {
        // TODO: Implementar llamada edición de hecho
        return null;
    }
}