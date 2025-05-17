package __tpa_mi_no_grupo_07.controllers.ImportadorProxyController;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.services.IHechoService;


public class HechoController {
    private IHechoService hechoService;

    //@Autowired
    //private ISeederService seederService;

    //@GetMapping
//    public List<HechoOutputDTO> buscarTodas() {
//        return this.hechosService.buscarTodas();
//    }
    public void subirHecho(HechoInputDTO hechoInputDTO){
        this.hechoService.subirHecho(hechoInputDTO);
    }

    //@GetMapping("/inicializar")
//    public boolean inicializarDatos() {
//        this.seederService.init();
//        return true;
//    }
}
