package org.ServicioFrontEnd.controllers;


import lombok.RequiredArgsConstructor;
import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.dto.DomainDTO.HechoDTO;
import org.ServicioFrontEnd.services.ColeccionService;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import java.util.Collections;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final HechoService hechoService;
    private final ColeccionService coleccionService;

    @GetMapping({"/PaginaPrincipal"})
    public String paginaPrincipal() {
        // Renderiza templates/compartidas/PaginaPrincipal.html
        hechoService.refresh();
        return "compartidas/PaginaPrincipal";
    }

    @GetMapping({"/", "/Index"})
    public String index(Model model) {
        try {
            // Obtener top 3 hechos
            List<HechoDTO> topHechos = hechoService.obtenerTop3Hechos()
                    .onErrorReturn(Collections.emptyList())
                    .block();

            // Obtener colección destacada
            ColeccionDTO topColeccion = coleccionService.obtenerColeccionConMasHechos()
                    .onErrorReturn(new ColeccionDTO())
                    .block();


            // Agregar al modelo usando put si addAttribute no funciona
            model.addAttribute("topHechos", topHechos);
            model.addAttribute("topColeccion", topColeccion);





        } catch (Exception e) {
            // En caso de error, usar valores por defecto
            model.addAttribute("topHechos", Collections.emptyList());
            model.addAttribute("topColeccion", new ColeccionDTO());
            System.err.println("Error en index: " + e.getMessage());
        }

        return "compartidas/Index";
    }
    @GetMapping({"/Legal"})
    public String legal() {
        // Renderiza templates/compartidas/Index.html
        return "compartidas/InfoLegalPrivacidad";
    }

    

}
