package org.ServicioEstatico.services.impl;

<<<<<<< HEAD:ServicioEstatico/src/main/java/__tpa_mi_no_grupo_07/services/impl/FuenteService.java
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Hecho;
import __tpa_mi_no_grupo_07.models.repository.IFuenteRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
=======
import org.ServicioEstatico.models.entities.Coleccion.Hecho;
import org.ServicioEstatico.models.repository.IFuenteRepository;
import org.ServicioEstatico.models.repository.IHechoRepository;
>>>>>>> 2523ca7671089e66e2a88ab1be4587c95702a163:ServicioEstatico/src/main/java/org/ServicioEstatico/services/impl/FuenteService.java
import __tpa_mi_no_grupo_07.models.repository.impl.HechoRepository;
import org.ServicioEstatico.services.IFuenteService;
import org.ServicioEstatico.models.dtos.Coleccion.HechoDTO;
import org.ServicioEstatico.models.dtos.Fuente.FuenteDTO;
import org.ServicioEstatico.models.dtos.Fuente.RutaDTO;
import org.ServicioEstatico.models.entities.Fuentes.AdapterImportadorCSV;
import org.ServicioEstatico.models.entities.Fuentes.Fuente;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


@Service
public class FuenteService implements IFuenteService{

    @Autowired
    IHechoRepository hechoRepository;

    @Autowired
    IFuenteRepository fuenteRepository;

    
    WebClient webClient;

    @Override
    public void importarHechosDeFuente(Fuente fuente){
        List<Hecho> hechos = fuente.getImportadorAdapter().importarFuente(fuente);
        hechoRepository.saveAll(hechos);
    }

    @Override
    public Long cargarFuente(String nombre, String ruta){
        Fuente fuente = new Fuente(nombre, ruta);
        fuente.setImportadorAdapter(new AdapterImportadorCSV());
        Long fuente_id = fuenteRepository.save(fuente).getId();
        hechoRepository.saveAll(fuente.importarFuente());
        return fuente_id;
    }

    @Override
    public List<Long> cargarFuentes(List<RutaDTO> rutas) {
        return rutas.stream().map(ruta -> this.cargarFuente(ruta.getNombre(), ruta.getRuta())).toList();
    }

    @Override
    public List<HechoDTO> buscarHechos() {
    //    System.out.println(">>> Spring está en el SERVICE.");
        var hechos = hechoRepository.findAll();
      //  System.out.println("hecho id en SERVICE" + hechos.get(0).getId());
        return hechos.stream().map(this::hechoToDTO).toList();
    }

    @Override
    public List<HechoDTO> buscarHechosDeFuente(String fuente_id) {
        var hechos = hechoRepository.findByFuenteId(Long.parseLong(fuente_id));
        return hechos.stream().map(this::hechoToDTO).toList();
    }

    @Override
    public void borrarHechos(List<HechoDTO> hechos){
        hechos.forEach(hecho -> hechoRepository.findById(hecho.getId()));
    }


    @Override
    public void borrarHecho(Long hecho_id){
        hechoRepository.deleteById(hecho_id);
    }

    @Override
    public void borrarFuente(Long fuente_id){
        
        var fuente = fuenteRepository.findById(fuente_id);
        var hechos = hechoRepository.findByFuenteId(fuente_id);

        // hechos.forEach(hecho -> hechoRepository.borrar_por_ID(hecho.getId()));

        hechoRepository.deleteAll(hechos);
        
        fuenteRepository.deleteById(fuente_id);
    }

    private HechoDTO hechoToDTO(Hecho hecho) {
        var hechoDTO = new HechoDTO();
//        hechoDTO.setId(hecho.getId());
//        hechoDTO.setCategoria(hecho.getCategoria().getTipo());
//        hechoDTO.setFecha_hecho(hecho.getFechaDelHecho().toString());
//        hechoDTO.setDescripcion(hecho.getDescripcion());
//        hechoDTO.setLatitud(hecho.getUbicacion().getLatitud());
//        hechoDTO.setLongitud(hecho.getUbicacion().getLongitud());
//        hechoDTO.setTitulo(hecho.getTitulo());
//        hechoDTO.setCreated_at(hecho.getFechaDeCarga().toString());
//        hechoDTO.setUpdated_at(hecho.getFechaActualizacion().toString());
//        hechoDTO.setRuta_fuente(hecho.getFuente().getRuta());
        hechoDTO.setId(hecho.getId());
     //   System.out.println("hecho id" + hechoDTO.getId());
        hechoDTO.setTitulo(hecho.getTitulo());
        hechoDTO.setDescripcion(hecho.getDescripcion());
        hechoDTO.setRuta_fuente(hecho.getFuente().getRuta());
        return hechoDTO;
    }

    public Fuente DTOToFuente(FuenteDTO fuenteDTO) {
        return new Fuente(
            fuenteDTO.getNombre(),
                fuenteDTO.getRuta());
    }

    @Override
    public List<Long> buscarFuentes() {
        return fuenteRepository.findAll().stream().map(fuente -> fuente.getId()).toList();
    }
}
