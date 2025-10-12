package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/visualizador")
public class VisualizadorController {

    private final WebApiCallerService webApiCallerService;

    public VisualizadorController(WebApiCallerService webApiCallerService) {
        this.webApiCallerService = webApiCallerService;
    }

    @GetMapping("/navegar-colecciones")
    public String showMainPage() {
        // Return the main page template (templates/compartidas/NavegarColecciones.html)
        return "compartidas/NavegarColecciones";
    }

    @GetMapping("/obtener-colecciones")
    public String fetchCollections() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

}
