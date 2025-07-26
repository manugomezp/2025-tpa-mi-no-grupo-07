package __tpa_mi_no_grupo_07.models.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import __tpa_mi_no_grupo_07.models.dtos.Coleccion.HechoDTO;
import __tpa_mi_no_grupo_07.models.dtos.Fuente.FuenteDTO;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.Fuente;
import __tpa_mi_no_grupo_07.services.IFuenteService;

@RestController
@CrossOrigin(origins = "http://localhost:8083")
public class EstaticoController{

    @Autowired
    private IFuenteService fuenteService;

    @GetMapping("/hechos")
    public List<HechoDTO> buscarHechos() {
      return fuenteService.buscarHechos();
    }
  
    @PostMapping("/cargarFuente")
    public boolean cargarFuente(@RequestBody FuenteDTO fuente) {
        fuenteService.importarHechosDeFuente(fuenteService.DTOToFuente(fuente));
      return true;
    }

    @PostMapping("/eliminarHechos")
    public boolean eliminarHechos(@RequestBody List<HechoDTO> hechos) {
        fuenteService.borrarHechos(hechos);
      return true;
    }


}
