package org.ServicioDinamico.controllers;

import org.ServicioDinamico.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class HechoController {
    @Autowired
    private IHechoService hechoService;


}
