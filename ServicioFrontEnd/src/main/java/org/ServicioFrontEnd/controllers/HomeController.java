package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final WebApiCallerService webApiCallerService;

    public HomeController(WebApiCallerService webApiCallerService) {
        this.webApiCallerService = webApiCallerService;
    }

    @GetMapping("/")
    public String home() {
        // TODO: populate model with data needed by the home layout when implemented
        return "compartidas/Index"; // Return the Index template (templates/compartidas/Index.html)
    }

    @GetMapping("/PaginaPrincipal")
    public String PaginaPrincipal(Model model) {
        // TODO: populate model with data needed by the home layout when implemented
        return "compartidas/PaginaPrincipal"; // Return the Index template (templates/compartidas/Index.html)
    }

    @GetMapping("/legal")
    public String legal() {
        return "compartidas/InfoLegalPrivacidad";
    }

    @GetMapping("/error")
    public String notFound(Model model) {
        // Provide values that the 404 template (which replaces ::contenido in base.html)
        // may use. These are safe defaults and can be extended later.
        model.addAttribute("titulo", "404 - Página no encontrada");
        model.addAttribute("descripcion", "La página que buscas no existe o fue movida.");
        model.addAttribute("showHomeBtn", true);
        return "compartidas/404"; // Retorna la vista "404.html"
    }

}
