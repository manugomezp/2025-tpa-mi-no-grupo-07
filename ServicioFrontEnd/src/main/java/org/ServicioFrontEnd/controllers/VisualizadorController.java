package org.ServicioFrontEnd.controllers;

import org.ServicioFrontEnd.dto.input.ColeccionInputDTO;
import org.ServicioFrontEnd.services.ColeccionService;
import org.ServicioFrontEnd.services.internal.WebApiCallerService;
import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ch.qos.logback.core.model.Model;
import lombok.RequiredArgsConstructor;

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

        // List<ColeccionInputDTO> colecciones = coleccionService.obtenerColecciones();

        // model.addAttribute("colecciones", colecciones);
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/hechos-en-mapa")
    public String showHechosEnMapa() {
        // Return the main page template (templates/compartidas/HechosEnMapa.html)
        return "compartidas/HechosEnMapa";
    }

}
