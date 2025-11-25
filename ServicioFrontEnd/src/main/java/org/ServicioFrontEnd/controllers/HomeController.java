package org.ServicioFrontEnd.controllers;

import lombok.RequiredArgsConstructor;
import org.ServicioFrontEnd.services.HechoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final HechoService hechoService;

    @GetMapping({"/PaginaPrincipal"})
    public String paginaPrincipal() {
        // Renderiza templates/compartidas/PaginaPrincipal.html
        hechoService.refresh();
        return "compartidas/PaginaPrincipal";
    }

    @GetMapping({"/", "/Index"})
    public String index() {
        // Renderiza templates/compartidas/Index.html
        return "compartidas/Index";
    }
    @GetMapping({"/Legal"})
    public String legal() {
        // Renderiza templates/compartidas/Index.html
        return "compartidas/InfoLegalPrivacidad";
    }

    

}
