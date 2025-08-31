package org.Agregador.controllers;

import org.Agregador.models.dtos.input.RutaFuenteDTO;
import org.Agregador.models.dtos.output.FuenteDTO;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.services.IFuenteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8007")
public class FuenteController {

    private final IFuenteService fuenteService;

    public FuenteController(IFuenteService fuenteService) {
        this.fuenteService = fuenteService;
    }

    // OBTENER LAS FUENTES DE LOS SERVICIOS ESTÁTICO Y PROXY
    // LAS CARGA EL ADMIN
    @PostMapping("/fuentes")
    public void cargarFuentes(@RequestBody List<RutaFuenteDTO> rutas){
        fuenteService.cargarFuentes(rutas);
    }

    @DeleteMapping("/fuente/{id}")
    public void eliminarFuente(@PathVariable Long id){
        fuenteService.eliminarFuente(id);
    }

    @GetMapping("/fuentes")
    public List<FuenteDTO> obtenerFuentes(){
       return fuenteService.buscar();
    }

}
