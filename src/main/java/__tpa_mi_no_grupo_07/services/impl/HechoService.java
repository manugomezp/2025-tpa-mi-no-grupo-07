package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoFuente;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.TipoOrigen;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Ubicacion;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.IHechoService;

import java.time.LocalDate;

import org.springframework.stereotype.Component;



@Component
public class HechoService implements IHechoService {
    //@Autowired
    private IHechoRepository hechosRepository;
    //private ICategoriaRepository categoriaRepository

    public  void subirHecho(HechoInputDTO hechoInputDTO){
        //var categoria = new Categoria("Categoria de Prueba");

//        hecho.setTitulo(hechoInputDTO.getTitulo());
//        hecho.setDescripcion(hechoInputDTO.getDescripcion());
//        hecho.setCategoria(categoria);
       // categoria.setId(1);
        String titulo = hechoInputDTO.getTitulo();
        String descrp = hechoInputDTO.getDescripcion();
        Ubicacion ubicacion = new Ubicacion (hechoInputDTO.getLatitud(),hechoInputDTO.getLongitud());
        LocalDate fecha = hechoInputDTO.getFecha();

      //  Fuente unaFuente = new Fuente("Fuente de Prueba", TipoFuente.DINAMICA);
        // Nos faltaria un singleton o Service Locator??
      //  var hecho = new Hecho(titulo, descrp, 2, ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE, fecha, TipoFuente.DINAMICA);
       // hechosRepository.guardar(hecho);
    }
}
