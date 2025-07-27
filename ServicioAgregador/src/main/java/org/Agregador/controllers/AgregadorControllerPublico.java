package org.Agregador.controllers;

import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.input.SolicitudInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.Agregador.services.IColeccionService;
import org.Agregador.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;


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
    public List<HechoOutputDTO> obtenerHechosConParam(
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
        return hechoService.FiltrarPorParametros(params);
    }

    @GetMapping("/colecciones")
    public List<ColeccionOutputDTO> obtenerColecciones() {
        return coleccionService.devuelveColeccionesDisponibles();

    }

    @GetMapping("/colecciones/{identificador}/hechos")
    public List<HechoOutputDTO> obtenerHechosDeColeccion(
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
        Long id = Long.parseLong(idColeccion);
        return coleccionService.filtrarHechosDeColeccion(id, params);
    }

    @GetMapping("/colecciones/{identificador}/hechos")
    public List<HechoOutputDTO> obtenerHechosDeColeccionConNavegacion(
            @PathVariable("identificador") String idColeccion,
            @RequestParam(required = false) String modoNav,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fecha_reporte_desde,
            @RequestParam(required = false) String fecha_reporte_hasta,
            @RequestParam(required = false) String fecha_acontecimiento_desde,
            @RequestParam(required = false) String fecha_acontecimiento_hasta,
            @RequestParam(required = false) String latitud,
            @RequestParam(required = false) String longitud
    ) {
        QueryParamsHechoInputDTO params = new QueryParamsHechoInputDTO(categoria, fecha_reporte_desde, fecha_reporte_hasta, fecha_acontecimiento_desde, fecha_acontecimiento_hasta, latitud, longitud);
        Long id = Long.parseLong(idColeccion);
        if(!Objects.equals(modoNav, "CURADA"))
            return coleccionService.filtrarHechosDeColeccion(id, params);
        else
            return coleccionService.navegacionCurada(id, params);
    }

    //TODO: Generar una solicitud de eliminacion a un hecho
    @PostMapping("/solicitudes")
    public void crearSolicitudes(SolicitudInputDTO solicitudInputDTO){
        iaServiceSolicitudEliminacion.recibirSolicitud(solicitudInputDTO);

    }

    //TODO: Navegación curada o irrestricta sobre una colección.


    @PostMapping("/colecciones/{identificador}/cambiarConsenso?consenso='unConsenso'")
    public void configurarNavegacion(@PathVariable("identificador") String id,
                                     @RequestParam("unConsenso") String consenso){
        coleccionService.cambiarConsenso(id, consenso);
    }

    
}
