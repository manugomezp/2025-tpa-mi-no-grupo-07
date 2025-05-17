package __tpa_mi_no_grupo_07.controllers.ImportadorProxyController;


import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.dtos.Coleccion.*;
import __tpa_mi_no_grupo_07.__tpa_mi_no_grupo_07.models.dtos.SolicitudEliminacion.*;


import __tpa_mi_no_grupo_07.models.dtos.Coleccion.ColeccionDTO;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.SolicitudEliminacion.SolicitudEliminacionDTO;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/api")
public class ImportadorProxyCatedraController {

    @GetMapping("/hechos")
    public ResponseEntity<List<HechoDTO>> obtenerHechos() {
        // TODO: Implementar lógica para obtener hechos
        return ResponseEntity.ok().build();
    }

    @GetMapping("/colecciones")
    public ResponseEntity<List<ColeccionDTO>> obtenerColecciones() {
        // TODO: Implementar lógica para obtener colecciones
        return ResponseEntity.ok().build();
    }

    @GetMapping("/colecciones/{identificador}/hechos")
    public ResponseEntity<List<HechoDTO>> obtenerHechosDeColeccion(@PathVariable String identificador) {
        // TODO: Implementar lógica para obtener hechos de una colección específica
        return ResponseEntity.ok().build();
    }

    @PostMapping("/solicitudes")
    public ResponseEntity<Void> crearSolicitud(@RequestBody SolicitudEliminacionDTO solicitud) {
        // TODO: Implementar lógica para crear una solicitud de eliminación
        return ResponseEntity.ok().build();
    }
}
