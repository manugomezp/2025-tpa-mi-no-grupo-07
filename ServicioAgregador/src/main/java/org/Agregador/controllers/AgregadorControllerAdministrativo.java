package org.Agregador.controllers;

import org.Agregador.models.dtos.input.ColeccionInputDTO;
import org.Agregador.models.dtos.input.QueryParamsHechoInputDTO;
import org.Agregador.models.dtos.output.ColeccionOutputDTO;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.services.IAServiceSolicitudEliminacion;
import org.Agregador.services.IColeccionService;
import org.Agregador.services.impl.ColeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost:3000")
public class AgregadorControllerAdministrativo {
    // ENTREGA 3
    // OPERACIONES CRUD
    // MODIFICACIÓN DEL ALGO DE CONSENSO
    // ETC

    @Autowired
    private IColeccionService coleccionService;
    @Autowired
    private IAServiceSolicitudEliminacion serviceSolicitudEliminacion;

    @PostMapping("/crearColeccion")
    public void crearColeccion(ColeccionInputDTO coleccionInputDTO)
    {
         coleccionService.crearColeccion(coleccionInputDTO);
    }

    @PostMapping("/borrarColeccion/:{identificador}")
    public void eliminarColeccion(@PathVariable("identificador") String id)
    {
        Long idColeccion = Long.parseLong(id);
        coleccionService.eliminarColeccion(idColeccion);
    }

    @PostMapping("/actualizarColeccion/:{identificador}")
    public void actualizarColeccion(ColeccionInputDTO coleccionInputDTO, @PathVariable String identificador) {
        coleccionService.actualizarColeccion(coleccionInputDTO);
    }

    @GetMapping("/obtenerColecciones")
    public List<ColeccionOutputDTO> obtenerColeccion() {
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
        long id = Long.parseLong(idColeccion);
        return coleccionService.filtrarHechosDeColeccion(id, params);
    }




    @PostMapping("/colecciones/{identificador}")
    public Boolean modificarConsensoDeColeccion(
            @PathVariable("identificador") String idColeccion,
            @RequestParam(required = true) String nuevoConsenso){
        return coleccionService.cambiarConsenso(idColeccion,nuevoConsenso);
    }

    // El FRONT debería guardar los ids de las fuentes y colecciones existentes para que el admin
    // elija entre esos al momento de hacer la solicitud.
    @PostMapping("/colecciones/{identificador}/agregarFuente?IdFuente={idFuente}")
    public void agregarFuente(
            @PathVariable("identificador") String idColeccion,
            @RequestParam(required = true) String idFuente){
        Long idCole = Long.parseLong(idColeccion);
        Long idFte = Long.parseLong(idFuente);
        coleccionService.agregarFuente(idCole, idFte);
    }
    @PostMapping("/colecciones/{identificador}/eliminarFuente?IdFuente={idFuente}")
    public void eliminarFuente(
            @PathVariable("identificador") String idColeccion,
            @RequestParam(required = true) String idFuente){
        Long idCole = Long.parseLong(idColeccion);
        Long idFte = Long.parseLong(idFuente);
        coleccionService.eliminarFuente(idCole, idFte);
    }



    //SOLICITUDES
    @PostMapping("/solicitudes/{identificador}/aceptar")
    public void aceptarSolicitud(
            @PathVariable("identificador") String idSolicitud){
        serviceSolicitudEliminacion.aceptarSolicitud(Long.valueOf(idSolicitud));
    }
    @PostMapping("/solicitudes/{identificador}/rechazar")
    public void rechazarSolicitud(
            @PathVariable("identificador") String idSolicitud){
        serviceSolicitudEliminacion.rechazarSolicitud(Long.valueOf(idSolicitud));
    }

}
