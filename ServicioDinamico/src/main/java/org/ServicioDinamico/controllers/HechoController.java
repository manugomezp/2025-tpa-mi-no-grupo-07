package org.ServicioDinamico.controllers;

import org.ServicioDinamico.models.dtos.input.HechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;
import org.ServicioDinamico.services.IHechoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8030")
public class HechoController {
    IHechoService hechoService;

    public HechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @PostMapping("/hecho")
    public void subirHecho(HechoInputDTO hechoInputDTO) {
        hechoService.subirHecho(hechoInputDTO);
    }

    @PutMapping("/hecho/e")
    public void editarHecho(HechoInputDTO hechoInputDTO) {
        hechoService.editarHecho(hechoInputDTO);  // Este endpoint ya sirve para aceptar un hecho. Del front cuando se haga click en aceptar, viene el boolean aceptado. Del lado del back validaremos que solo se haya editado ese campo si es perfil Administrador
    }


    @DeleteMapping("/hechos/{hecho_id}")
    public boolean eliminarHecho(@PathVariable String hecho_id) {
        hechoService.eliminarHecho(hecho_id);
        return true;
    }


    @GetMapping("/hechos/dinamica")
    public List<HechoOutputDTO> devolverHechos() {
        System.out.println(">>> SIZE HECHOS OUTPUT DTO EN CONTROLLER " + hechoService.devolverHechos().size());
        System.out.println(">>> ID HECHO X OUTPUT DTO EN CONTROLLER " + hechoService.devolverHechos().get(0).getId());

        return hechoService.devolverHechos();
    }



    @GetMapping("/hechos/pendiente_validacion")
    public List<HechoOutputDTO> devolverHechoPendientesDeValidacion(){
        return hechoService.obtenerHechosPendientesDeValidacion();
    }
    @PutMapping("/hecho")
    public void aceptarHecho(HechoInputDTO hechoInputDTO){
        hechoService.subirHecho(hechoInputDTO);
    }
}

