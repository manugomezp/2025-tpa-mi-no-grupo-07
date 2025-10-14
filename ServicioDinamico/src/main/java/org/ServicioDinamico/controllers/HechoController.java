package org.ServicioDinamico.controllers;

import org.ServicioDinamico.models.dtos.input.CreacionHechoInputDTO;
import org.ServicioDinamico.models.dtos.input.EdicionHechoInputDTO;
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
    public void crearHecho(@RequestBody CreacionHechoInputDTO creacionHechoInputDTO) {
        this.hechoService.crearHecho(creacionHechoInputDTO);
    }

    @PutMapping("/hecho")
    public void editarHecho(@RequestBody EdicionHechoInputDTO edicionHechoInputDTO) {
        this.hechoService.editarHecho(edicionHechoInputDTO);  // Este endpoint ya sirve para aceptar un hecho. Del front cuando se haga click en aceptar, viene el boolean aceptado. Del lado del back validaremos que solo se haya editado ese campo si es perfil Administrador
    }

    @GetMapping("/hechos/{id}")
    public List<HechoOutputDTO> hechosEditables(@PathVariable Long id){
        return this.hechoService.devolverHechosEditables(id);
    }

    @PatchMapping("/hecho/{id}/aprobar")
    public void aprobarHecho(@PathVariable Long id) {
        this.hechoService.aprobarHecho(id);
    }

    @DeleteMapping("/hechos")
    public boolean eliminarHecho(@RequestBody Long hecho_id) {
        this.hechoService.eliminarHecho(hecho_id);
        return true;
    }


    @GetMapping("/hechos/dinamica")
    public List<HechoOutputDTO> devolverHechos() {

        return this.hechoService.devolverHechos();
    }

    @GetMapping("/hechos/pendiente_validacion")
    public List<HechoOutputDTO> devolverHechoPendientesDeValidacion(){
        return hechoService.obtenerHechosPendientesDeValidacion();
    }

}

