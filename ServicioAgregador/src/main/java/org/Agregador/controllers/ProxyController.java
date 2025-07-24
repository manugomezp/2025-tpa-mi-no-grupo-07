package org.Agregador.controllers;

import org.Agregador.services.IAServiceProxy;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ProxyController{
    IAServiceProxy aServiceProxy;
    @GetMapping("/hechos")
    public Boolean pedirHechos() {
        aServiceProxy.obtenerHechosProxy();
        return true;
    }


}
