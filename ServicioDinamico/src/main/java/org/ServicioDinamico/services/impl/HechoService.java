package org.ServicioDinamico.services.impl;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.ServicioDinamico.models.dtos.input.ContenidoMultimediaDTO;
import org.ServicioDinamico.models.dtos.input.CreacionHechoInputDTO;
import org.ServicioDinamico.models.dtos.input.EdicionHechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;
import org.ServicioDinamico.models.entities.Hechos.*;
import org.ServicioDinamico.models.repository.ICategoriaRepository;
import org.ServicioDinamico.models.repository.IHechoHistorialRepository;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.ServicioDinamico.services.IHechoService;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class HechoService implements IHechoService {
    @Autowired
    private IHechoRepository hechosRepository;
    @Autowired
    private ICategoriaRepository categoriaRepository;
    @Autowired
    private IHechoHistorialRepository hechoHistorialRepository;

    public void crearHecho(CreacionHechoInputDTO creacionHechoInputDTO) {
        Long idUsuario;
        Categoria categoria;

        System.out.println(">>> HechoInputDto recibido: " + creacionHechoInputDTO);
        System.out.println(">>> Titulo: " + creacionHechoInputDTO.getTitulo());
        System.out.println(">>> CategoriaId: " + creacionHechoInputDTO.getCategoriaId());

        String titulo = creacionHechoInputDTO.getTitulo();
        String descrp = creacionHechoInputDTO.getDescripcion();
        Ubicacion ubicacion = new Ubicacion(creacionHechoInputDTO.getLatitud(), creacionHechoInputDTO.getLongitud());
        LocalDateTime fecha_del_hecho =creacionHechoInputDTO.getFechaDelHecho().atStartOfDay();
        if(creacionHechoInputDTO.getIdUsuario() == null)
            idUsuario = 0L;
        else
            idUsuario = creacionHechoInputDTO.getIdUsuario();

        if(creacionHechoInputDTO.getCategoriaId() == null || !categoriaRepository.existsById(creacionHechoInputDTO.getCategoriaId()))
             categoria = null;
        else {
           categoria = categoriaRepository.findById(creacionHechoInputDTO.getCategoriaId()).get();
        }

        List<ContenidoMultimedia> contenidosMultimedia =
                Optional.ofNullable(creacionHechoInputDTO.getContenidosMultimedia())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(this::mapperContenidoMultimedia)
                        .toList();


        Hecho hecho = new Hecho(titulo, descrp, categoria,contenidosMultimedia , ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE, fecha_del_hecho, idUsuario);
        hechosRepository.save(hecho);
    }

    @Transactional
    //public void editarHecho(HechoInputDTO hechoInputDTO, Usuario usuario)
    public void editarHecho(EdicionHechoInputDTO edicionHechoInputDTO){
        int limite_dias_para_editar = 7;
        var hecho = hechosRepository.findById(edicionHechoInputDTO.getId())
                .orElseThrow(() -> new RuntimeException("Hecho no encontrado"));

        // Validar ventana de 7 días
        if (hecho.getFechaDeCarga().plusDays(limite_dias_para_editar).isAfter(LocalDateTime.now())) {

            // --- Guardar estado anterior en historial ---
            HechoHistorial historial = new HechoHistorial();
            historial.setHecho(hecho);
            historial.setTitulo(hecho.getTitulo());
            historial.setDescripcion(hecho.getDescripcion());
            historial.setFechaActualizacion(LocalDateTime.now());
            //historial.setUsuario(usuario); // usuario que hizo la modificación TODO
            hechoHistorialRepository.save(historial);

            // --- Actualizar el hecho ---
            hecho.setTitulo(edicionHechoInputDTO.getTitulo());
            hecho.setDescripcion(edicionHechoInputDTO.getDescripcion());

            Categoria categoria = categoriaRepository.findById(edicionHechoInputDTO.getCategoriaId())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
            hecho.setCategoria(categoria);

            Ubicacion ubicacion = new Ubicacion(edicionHechoInputDTO.getLatitud(), edicionHechoInputDTO.getLongitud());
            hecho.setUbicacion(ubicacion);

            List<ContenidoMultimedia> contenidosMultimedia = edicionHechoInputDTO.getContenidosMultimedia()
                    .stream()
                    .map(this::mapperContenidoMultimedia)
                    .toList();
            hecho.setContenidosMultimedia(contenidosMultimedia);

            hecho.setProcesado(false);
            hecho.setFechaActualizacion(LocalDateTime.now());

            hechosRepository.save(hecho);
        }
    }

    @Override
    public void aprobarHecho(long hecho_id) {
        Hecho hecho = hechosRepository.findById(hecho_id)
                .orElseThrow(() -> new RuntimeException("Hecho no encontrado"));
        hecho.setValidado(true);
        hechosRepository.save(hecho);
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
            dto.setIdUsuario(hecho.getIdUsuario());
            dto.setTitulo(hecho.getTitulo());
            dto.setDescripcion(hecho.getDescripcion());

            dto.setCategoria(hecho.getCategoria().getTipo());
            dto.setLatitud(hecho.getUbicacion().getLatitud());
            dto.setLongitud(hecho.getUbicacion().getLongitud());
            dto.setReferencia(hecho.getUbicacion().getReferencia());
            dto.setFechaDelHecho(hecho.getFechaDelHecho().toString());
            dto.setFechaDeCarga(hecho.getFechaDeCarga().toString());
            dto.setFechaDeActualizacion(hecho.getFechaActualizacion().toString());
            dto.setContenidoMultimedia(hecho.getContenidosMultimedia().stream().map(this::mappearCMDTO).collect(Collectors.toList()));
            dto.setIdUsuario(hecho.getIdUsuario());

            return dto;
        }

        public List<HechoOutputDTO> obtenerHechosPendientesDeValidacion(){
            return hechosRepository.buscarPendientesValidacion().stream().map(this::hechoToDTO).toList();
        }



    @Override
    public void eliminarHecho(Long hecho_id) {
        var hecho = hechosRepository.findById(hecho_id).get();
        hecho.setEliminado(true);
        hechosRepository.save(hecho);
    }




        @Override
        public List<HechoOutputDTO> devolverHechos(){
            System.out.println(">>> ID HECHO X EN SERVICE " + hechosRepository.buscarATodos().get(0).getId());
            System.out.println(">>> CANTIDAD HECHO X OUTPUT DTO EN SERVICE " + hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList().size());
            System.out.println(">>> ID HECHO X OUTPUT DTO EN SERVICE " + hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList().get(0).getId());
            return hechosRepository.buscarATodos().stream().map(this::hechoToDTO).toList();
        }
        @Override
        public List<HechoOutputDTO> devolverHechosEditables(Long idUsuario){
            return hechosRepository.buscarPorUsuario(idUsuario).stream().map(this::hechoToDTO).toList();
        }




}