package ar.edu.utn.frba.dds.services.impl;

import ar.edu.utn.frba.dds.models.dtos.HechoInputDTO;
import ar.edu.utn.frba.dds.models.dtos.HechoOutputDTO;
import ar.edu.utn.frba.dds.models.entities.Coleccion.*;
import ar.edu.utn.frba.dds.models.entities.Fuentes.Fuente;
import ar.edu.utn.frba.dds.models.repositories.IHechosRepository;
import ar.edu.utn.frba.dds.services.IHechosService;

import java.time.LocalDate;
import java.util.List;

public class HechosService implements IHechosService {
    //@Autowired
    private IHechosRepository hechosRepository;
    //private ICategoriaRepository categoriaRepository

    public  void subirHecho(HechoInputDTO hechoInputDTO){
        var categoria = new Categoria("Categoria de Prueba");

//        hecho.setTitulo(hechoInputDTO.getTitulo());
//        hecho.setDescripcion(hechoInputDTO.getDescripcion());
//        hecho.setCategoria(categoria);
        categoria.setId(1);
        String titulo = hechoInputDTO.getTitulo();
        String descrp = hechoInputDTO.getDescripcion();
        Ubicacion ubicacion = hechoInputDTO.getUbicacion();
        LocalDate fecha = hechoInputDTO.getFecha();
        Fuente unaFuente = new Fuente("Fuente de Prueba", TipoFuente.DINAMICA);

        var hecho = new Hecho(titulo, descrp, categoria, ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE, fecha, unaFuente);
        hechosRepository.guardar(hecho);
    }
}
