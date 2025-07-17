package org.Agregador.controllers;

import org.Agregador.services.impl.AServiceEstatica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:XXXX")
public class EstaticaController{
    AServiceEstatica aServiceEstatica;
    @GetMapping("/hechos")
    public Boolean pedirHechos() {
        aServiceEstatica.obtenerHechosEstatica().subscribe();
        return true;
    }


}
