package ar.edu.utn.frba.dds.controllers;

import ar.edu.utn.frba.dds.models.dtos.HechoInputDTO;
import ar.edu.utn.frba.dds.models.dtos.HechoOutputDTO;
import ar.edu.utn.frba.dds.services.IHechosService;

public class HechosController {
    private IHechosService hechosService;

    //@Autowired
    //private ISeederService seederService;

    //@GetMapping
//    public List<HechoOutputDTO> buscarTodas() {
//        return this.hechosService.buscarTodas();
//    }
    public void subirHecho(HechoInputDTO hechoInputDTO){
        this.hechosService.subirHecho(hechoInputDTO);
    }

    //@GetMapping("/inicializar")
//    public boolean inicializarDatos() {
//        this.seederService.init();
//        return true;
//    }
}
