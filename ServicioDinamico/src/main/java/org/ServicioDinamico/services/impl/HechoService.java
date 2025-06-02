package org.ServicioDinamico.services.impl;

import org.ServicioDinamico.models.dtos.input.HechoInputDTO;
import org.ServicioDinamico.models.repository.ICategoriaRepository;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.ServicioDinamico.services.IHechoService;
import org.ServicioDinamico.models.entities.Hechos.Categoria;
import org.ServicioDinamico.models.entities.Hechos.Hecho;
import org.ServicioDinamico.models.entities.Hechos.Ubicacion;
import org.ServicioDinamico.models.entities.Hechos.TipoOrigen;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechosRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

    public  void subirHecho(HechoInputDTO hechoInputDTO){
        //var categoria = new Categoria("Categoria de Prueba");

//        hecho.setTitulo(hechoInputDTO.getTitulo());
//        hecho.setDescripcion(hechoInputDTO.getDescripcion());
//        hecho.setCategoria(categoria);
        // categoria.setId(1);
        String titulo = hechoInputDTO.getTitulo();
        String descrp = hechoInputDTO.getDescripcion();
        Ubicacion ubicacion = new Ubicacion (hechoInputDTO.getLatitud(),hechoInputDTO.getLongitud());
        // TODO El imput DTO sabe/conoce el tipo Date?
        LocalDateTime fecha = hechoInputDTO.getFecha();
        Categoria categoria = categoriaRepository.buscarID(hechoInputDTO.getCategoriaId());


        // Nos faltaria un singleton o Service Locator??
        var hecho = new Hecho(titulo, descrp, categoria, ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE, fecha);
        hechosRepository.guardar(hecho);
    }

}


//
//
//    public void editarhecho(HechoInputDTO hechoInputDTO){
//        // TODO mas adeante. Validar permisos del usuario. Y validad si quien pide editar el hecho es quien lo creó
//        Integer limite_dias_para_editar = 7;
//        var hecho = hechosRepository.buscarID(hechoInputDTO.getId());
//
//        if(hecho.getfechaDeCarga().plusDays(limite_dias_para_editar) > LocalDateTime.now(){
//            if(hechoInputDTO.getDescripcion()!=null && hechoInputDTO.getDescripcion()!=hecho.getDescripcion()){
//                hecho.setDescripcion(hechoInputDTO.getDescripcion());
//            };
//
//            if(hechoInputDTO.getTitle()!=hecho.getTitle()){
//                hecho.setTitle(hechoInputDTO.setTitle());
//            };
//            if(hechoInputDTO.getCategoria()!=hecho.getCategoria()){
//                hecho.getCategoria(hechoInputDTO.getCategoria());
//            };
//            if(hechoInputDTO.getCategoria()!=hecho.getCategoria()){
//                hecho.getCategoria(hechoInputDTO.getCategoria());
//            };
//
//
//        }
//
//
//
//    }

