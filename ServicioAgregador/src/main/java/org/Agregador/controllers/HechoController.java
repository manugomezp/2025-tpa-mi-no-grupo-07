package org.Agregador.controllers;


import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class HechoController {
    @Autowired
    private IHechoService hechoService;

    //@Autowired
    //private ISeederService seederService;

    /*@GetMapping
    public List<HechoOutputDTO> buscarTodas() {
        return this.hechoService.buscarTodas();
    }*/

    public void subirHecho(HechoInputDTO hechoInputDTO){
        this.hechoService.subirHecho(hechoInputDTO);
    }

    //@GetMapping("/inicializar")
//    public boolean inicializarDatos() {
//        this.seederService.init();
//        return true;
//    }
}
