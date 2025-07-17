package org.Agregador.controllers;

import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.services.IColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class AgregadorControllerPublico {
    @Autowired
    private IColeccionService coleccionService;


    @GetMapping("/hechos")
    public Boolean obtenerHechosConParam(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String ubicacion
    ) {
        //
        return true;
    }
    @GetMapping("/hechos")
    public Boolean obtenerHechos() {
        //
        return true;
    }
    @GetMapping("/colecciones")
    public Boolean obtenerColecciones() {
        coleccionService.devuelveColeccionesDisponibles();
        return true;
    }
    @GetMapping("/colecciones/:identificador/hechos")
    public Boolean obtenerHechosDeColeccion() {

        return true;
    }
    @PostMapping("/solicitudes")
    public Boolean crearSolicitudes(List<SolicitudInputDTO> solicitudesInputDTO){
        //
        return true;
    }


}
