package __tpa_mi_no_grupo_07.models.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.services.IFuenteService;

@RestController
@CrossOrigin(origins = "http://localhost:8082")
public class ProxyController {
    @Autowired
    private IFuenteService fuenteService;

    @GetMapping("/hechos")
    public List<HechoDTO> buscarHechos() {
      return fuenteService.buscarHechos();
    }
  
    @DeleteMapping("/hechos")
    public boolean eliminarHechos(@RequestBody List<HechoDTO> hechos) {
        fuenteService.borrarHechos(hechos);
      return true;
    }

    @PostMapping("/fuente")
    public boolean cargarFuente(@RequestBody FuenteDTO fuente) {
        fuenteService.cargarFuente(fuente);

      return true;
    }
}
