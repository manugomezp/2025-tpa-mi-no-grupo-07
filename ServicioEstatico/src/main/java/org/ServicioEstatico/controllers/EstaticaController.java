package org.ServicioEstatico.controllers;

import org.ServicioEstatico.models.dtos.output.HechoOutputDTO;
import org.ServicioEstatico.services.IEstaticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8083")
public class EstaticaController {

  @Autowired
  private IEstaticaService estaticaService;

  @GetMapping("/hechos")
  public List<HechoOutputDTO> buscar_hechos() {
    return estaticaService.obtener_hechos();
  }

  @PostMapping("/cargarHechos")
  public boolean cargarHechos(@RequestBody String path) {
    estaticaService.cargar_dataset(path);
    return true;
  }
}
