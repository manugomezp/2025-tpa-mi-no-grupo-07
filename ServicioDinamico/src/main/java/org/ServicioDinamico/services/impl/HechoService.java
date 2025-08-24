package org.ServicioDinamico.services.impl;

import org.ServicioDinamico.models.dtos.input.ContenidoMultimediaDTO;
import org.ServicioDinamico.models.dtos.input.HechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;
import org.ServicioDinamico.models.entities.Hechos.*;
import org.ServicioDinamico.models.repository.ICategoriaRepository;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.ServicioDinamico.services.IHechoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechosRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;

    public void subirHecho(HechoInputDTO hechoInputDTO) {
        String titulo = hechoInputDTO.getTitulo();
        String descrp = hechoInputDTO.getDescripcion();
        Ubicacion ubicacion = new Ubicacion(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud());
        LocalDateTime fecha_del_hecho = LocalDateTime.parse(hechoInputDTO.getFechaDelHecho());
        Categoria categoria = categoriaRepository.buscar_por_ID(hechoInputDTO.getCategoriaId());

        List<ContenidoMultimedia> contenidosMultimedia = hechoInputDTO.getContenidosMultimedia()
                .stream()
                .map(this::mapperContenidoMultimedia)
                .toList();

        Hecho hecho = new Hecho(titulo, descrp, categoria,contenidosMultimedia , ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE, fecha_del_hecho);
        hechosRepository.guardar(hecho);
    }

    public void editarHecho(HechoInputDTO hechoInputDTO) {

        int limite_dias_para_editar = 7;
        var hecho = hechosRepository.buscarID(hechoInputDTO.getId());

        if (hecho.getFechaDeCarga().plusDays(limite_dias_para_editar).isAfter(LocalDateTime.now())) {

            hecho.setTitulo(hechoInputDTO.getTitulo());
            hecho.setDescripcion(hechoInputDTO.getDescripcion());
            Categoria categoria = categoriaRepository.buscar_por_ID(hechoInputDTO.getCategoriaId());
            hecho.setCategoria(categoria);
            Ubicacion ubicacion = new Ubicacion(hechoInputDTO.getLatitud(), hechoInputDTO.getLongitud());
            hecho.setUbicacion(ubicacion);

            List<ContenidoMultimedia> contenidosMultimedia = hechoInputDTO.getContenidosMultimedia()
                    .stream()
                    .map(this::mapperContenidoMultimedia)
                    .toList();

            hecho.setContenidosMultimedia(contenidosMultimedia);
            hecho.setProcesado(false);
            hechosRepository.actualizar(hecho);
        }
    }

        private ContenidoMultimedia mapperContenidoMultimedia (ContenidoMultimediaDTO dto){
            ContenidoMultimedia contenidoMultimedia= new ContenidoMultimedia();

            contenidoMultimedia.setRuta(dto.getRuta());
            TipoMultimedia tipo = TipoMultimedia.valueOf(dto.getTipo().toUpperCase());
            contenidoMultimedia.setTipo(tipo);

            return contenidoMultimedia;
        }

        private ContenidoMultimediaDTO mappearCMDTO (ContenidoMultimedia contenidoMultimedia){
            ContenidoMultimediaDTO cmDTO = new ContenidoMultimediaDTO();

            cmDTO.setRuta(contenidoMultimedia.getRuta());
            cmDTO.setTipo(contenidoMultimedia.getTipo().toString());

            return cmDTO;
        }


        public HechoOutputDTO hechoToDTO(Hecho hecho){
            HechoOutputDTO dto = new HechoOutputDTO();
            dto.setId(hecho.getId());
            dto.setTitulo(hecho.getTitulo());
            dto.setDescripcion(hecho.getDescripcion());
//            dto.setId(hecho.getId());
//            dto.setCategoria(hecho.getCategoria().getTipo());
//            dto.setLatitud(hecho.getLatitud());
//            dto.setLongitud(hecho.getLongitud());
//            dto.setFechaDelHecho(hecho.getFechaDelHecho().toString());
//            dto.setFechaDeCarga(hecho.getFechaDeCarga().toString());
//            dto.setFechaDeActualizacion(hecho.getFechaActualizacion().toString());
//            dto.setContenidoMultimedia(hecho.getContenidosMultimedia().stream().map(this::mappearCMDTO).collect(Collectors.toList()));

            return dto;
        }

        public List<HechoOutputDTO> obtenerHechosPendientesDeValidacion(){
            return hechosRepository.buscarPendientesValidacion().stream().map(this::hechoToDTO).toList();
        }



    public void aceptarHecho(HechoInputDTO hechoInputDTO){
            var hecho = hechosRepository.buscarID(hechoInputDTO.getId());
            hecho.setValidado(true);
        }

    @Override
    public void eliminarHecho(String hecho_id) {
        var hecho = hechosRepository.buscarID(Long.parseLong(hecho_id));
        hecho.setEliminado(true);
    }


    public void rechazarHecho(HechoInputDTO hechoInputDTO){
            hechosRepository.borrar_por_ID(hechoInputDTO.getId());
        }

        @Override
        public List<HechoOutputDTO> devolverHechos(){
            System.out.println(">>> ID HECHO X EN SERVICE " + hechosRepository.buscarATodos().get(0).getId());
            System.out.println(">>> CANTIDAD HECHO X OUTPUT DTO EN SERVICE " + hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList().size());
            System.out.println(">>> ID HECHO X OUTPUT DTO EN SERVICE " + hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList().get(0).getId());
            return hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList();
        }




}