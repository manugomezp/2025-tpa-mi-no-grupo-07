package __tpa_mi_no_grupo_07.controllers;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.dtos.output.HechoOutputDTO;
import __tpa_mi_no_grupo_07.services.IHechoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


public class HechoController {
    @Autowired
    private IHechoService hechoService;

    //@Autowired
    //private ISeederService seederService;

    /*@GetMapping
    public List<HechoOutputDTO> buscarTodas() {
        return this.hechoService.buscarTodas();
    }*/

    public void subirHecho(HechoInputDTO hechoInputDTO){
        this.hechoService.subirHecho(hechoInputDTO);
    }

    //@GetMapping("/inicializar")
//    public boolean inicializarDatos() {
//        this.seederService.init();
//        return true;
//    }
}
