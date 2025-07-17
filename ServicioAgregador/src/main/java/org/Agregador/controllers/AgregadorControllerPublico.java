package org.Agregador.controllers;

import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.Agregador.services.IColeccionService;
import org.Agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost:3000")

public class AgregadorControllerPublico {
    @Autowired
    private IColeccionService coleccionService;
    @Autowired
    private IAServiceSolicitudEliminacion iaServiceSolicitudEliminacion;
    @Autowired
    private IHechoService hechoService;


    @GetMapping("/hechos")
    public Boolean obtenerHechosConParam(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String latitud,
            @RequestParam(required = false) String longitud
    )
    {
        QueryParamsHechoInputDTO params = new QueryParamsHechoInputDTO(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, latitud, longitud);
        List<Hecho> hechos = hechoService.FiltrarPorParametros(params);
        //TODO DEVOLVER HECHOS
        return true;
    }

    @GetMapping("/colecciones")
    public Boolean obtenerColecciones() {
        coleccionService.devuelveColeccionesDisponibles();
        return true;
    }

    @GetMapping("/colecciones/{identificador}/hechos")
    public Boolean obtenerHechosDeColeccion(
            @PathVariable("identificador") String idColeccion,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String latitud,
            @RequestParam(required = false) String longitud
    ) {
        QueryParamsHechoInputDTO params = new QueryParamsHechoInputDTO(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, latitud, longitud);
        long id = Long.parseLong(idColeccion);
        List<Hecho> hechos = coleccionService.filtrarHechosDeColeccion(id, params);
        return true;
    }

    @PostMapping("/solicitudes")
    public Boolean crearSolicitudes(SolicitudInputDTO solicitudInputDTO){
        iaServiceSolicitudEliminacion.recibirSolicitud(solicitudInputDTO);
        return true;
    }


}
