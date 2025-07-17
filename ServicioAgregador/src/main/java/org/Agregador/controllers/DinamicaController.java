package org.Agregador.controllers;

import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:XXXX")
public class DinamicaController{
    AServiceDinamica aServiceDinamica;
    @GetMapping("/hechos")
    public Boolean pedirHechos() {
        aServiceDinamica.obtenerHechosDinamica().subscribe();
        return true;
    }
}
