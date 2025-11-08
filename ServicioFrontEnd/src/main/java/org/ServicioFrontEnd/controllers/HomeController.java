package org.ServicioFrontEnd.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/PaginaPrincipal"})
    public String paginaPrincipal() {
        // Renderiza templates/compartidas/PaginaPrincipal.html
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
