package org.ServicioFrontEnd.controllers;


import org.ServicioFrontEnd.dto.DomainDTO.ColeccionDTO;
import org.ServicioFrontEnd.services.ColeccionService;
import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;

@Controller
@RequestMapping("/visualizador")
public class VisualizadorController {

@Autowired
ColeccionService coleccionService;


    @GetMapping("/navegar-colecciones")
    public String showMainPage() {
        // Return the main page template (templates/compartidas/NavegarColecciones.html)
        return "compartidas/NavegarColecciones";
    }

    @GetMapping("/obtener-colecciones")
    public String fetchCollections(Model model) {

        Mono<List<ColeccionDTO>> colecciones = coleccionService.obtenerColecciones();
        model.addAttribute("colecciones", colecciones);
        return "colecciones/lista";
        // model.addAttribute("colecciones", colecciones);
        //throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/hechos-en-mapa")
    public String showHechosEnMapa() {
        // Return the main page template (templates/compartidas/HechosEnMapa.html)
        return "compartidas/HechosEnMapa";
    }

}
