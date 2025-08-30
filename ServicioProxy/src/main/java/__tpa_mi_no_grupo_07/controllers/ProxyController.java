package __tpa_mi_no_grupo_07.controllers;

import java.util.List;

import __tpa_mi_no_grupo_07.models.dtos.Fuente.RutaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.services.IFuenteService;

@RestController
@CrossOrigin(origins = "http://localhost:8040")
public class ProxyController {
    @Autowired
    private IFuenteService fuenteService;

    @GetMapping("/hechos/proxy")
    public List<HechoDTO> buscarHechos() {
      return fuenteService.buscarHechos();
    }
    @GetMapping("/hechos/{fuente_id}")
    public List<HechoDTO> buscarHechosDeFuente(@PathVariable String fuente_id) {
      return fuenteService.buscarHechosDeFuente(fuente_id);
    }
  
    @DeleteMapping("/hechos/{hecho_id}")
    public boolean eliminarHecho(@PathVariable String hecho_id) {
        fuenteService.borrarHecho(hecho_id);
      return true;
    }

//    @PostMapping("/fuentes")
//    public Long cargarFuente(@RequestParam String nombre, @RequestParam String ruta) {
//      return fuenteService.cargarFuente(nombre, ruta);
//    }

    // MANU-- 29-08
    @PostMapping("/fuentes")
    public List<Long> cargarFuente(@RequestBody List<RutaDTO> rutas) {
        return fuenteService.cargarFuentes(rutas);
    }

    @DeleteMapping("/fuentes/{fuente_id}")
    public boolean eliminarFuente(@PathVariable Long fuente_id) {
        fuenteService.borrarFuente(fuente_id);
      return true;
    }
}
