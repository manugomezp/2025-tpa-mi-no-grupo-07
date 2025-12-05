package org.ServicioDinamico.services.impl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.ServicioDinamico.exceptions.ForbiddenException;
import org.ServicioDinamico.models.dtos.input.ContenidoMultimediaDTO;
import org.ServicioDinamico.models.dtos.input.CreacionHechoInputDTO;
import org.ServicioDinamico.models.dtos.input.EdicionHechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;
import org.ServicioDinamico.models.entities.Hechos.*;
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
//    @Autowired
//    private ICategoriaRepository categoriaRepository;
    @Autowired
    private IHechoHistorialRepository hechoHistorialRepository;

    public void crearHecho(CreacionHechoInputDTO creacionHechoInputDTO, Long authenticatedUserId) {
        System.out.println(">>> HechoInputDto recibido: " + creacionHechoInputDTO);
        System.out.println(">>> Titulo: " + creacionHechoInputDTO.getTitulo());
        System.out.println(">>> CategoriaId: " + creacionHechoInputDTO.getCategoria());
        System.out.println(">>> UserID: " + authenticatedUserId);

        String titulo = creacionHechoInputDTO.getTitulo();
        String descrp = creacionHechoInputDTO.getDescripcion();
        Ubicacion ubicacion = new Ubicacion(creacionHechoInputDTO.getLatitud(), creacionHechoInputDTO.getLongitud());
        LocalDateTime fecha_del_hecho = creacionHechoInputDTO.getFechaDelHecho().atStartOfDay();

        List<ContenidoMultimedia> contenidosMultimedia =
                Optional.ofNullable(creacionHechoInputDTO.getContenidosMultimedia())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(this::mapperContenidoMultimedia)
                        .toList();

        // Use authenticated user's ID instead of DTO value for security
        Hecho hecho = new Hecho(titulo, descrp, creacionHechoInputDTO.getCategoria(),
                contenidosMultimedia, ubicacion, TipoOrigen.CARGA_CONTRIBUYENTE,
                fecha_del_hecho, authenticatedUserId);
        hechosRepository.save(hecho);
    }

    @Transactional
    public void editarHecho(EdicionHechoInputDTO edicionHechoInputDTO, Long authenticatedUserId, String userRole) {
        int limite_dias_para_editar = 7;
        var hecho = hechosRepository.findById(edicionHechoInputDTO.getId())
                .orElseThrow(() -> new RuntimeException("Hecho no encontrado"));

        // AUTHORIZATION: Verify ownership (unless user is ADMIN)
        if (!"ADMIN".equals(userRole)) {
            if (!hecho.getIdUsuario().equals(authenticatedUserId)) {
                throw new ForbiddenException("You can only edit your own Hechos");
            }
        }

        // Validar ventana de 7 días
        if (hecho.getFechaDeCarga().plusDays(limite_dias_para_editar).isAfter(LocalDateTime.now())) {

            // --- Guardar estado anterior en historial ---
            HechoHistorial historial = new HechoHistorial();
            historial.setHecho(hecho);
            historial.setTitulo(hecho.getTitulo());
            historial.setDescripcion(hecho.getDescripcion());
            historial.setFechaActualizacion(LocalDateTime.now());
            hechoHistorialRepository.save(historial);

            // --- Actualizar el hecho ---
            hecho.setTitulo(edicionHechoInputDTO.getTitulo());
            hecho.setDescripcion(edicionHechoInputDTO.getDescripcion());

            hecho.setCategoria(edicionHechoInputDTO.getCategoria());

            Ubicacion ubicacion = new Ubicacion(edicionHechoInputDTO.getLatitud(), edicionHechoInputDTO.getLongitud());
            hecho.setUbicacion(ubicacion);

            // Update contenidosMultimedia collection (don't replace, clear and add for orphanRemoval)
            hecho.getContenidosMultimedia().clear();
            List<ContenidoMultimedia> nuevosContenidos = edicionHechoInputDTO.getContenidosMultimedia()
                    .stream()
                    .map(this::mapperContenidoMultimedia)
                    .collect(Collectors.toList());
            hecho.getContenidosMultimedia().addAll(nuevosContenidos);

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

            dto.setCategoria(hecho.getCategoria());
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
    public void eliminarHecho(Long hecho_id, Long authenticatedUserId, String userRole) {
        var hecho = hechosRepository.findById(hecho_id)
                .orElseThrow(() -> new RuntimeException("Hecho no encontrado"));

        // AUTHORIZATION: Verify ownership (unless user is ADMIN)
        if (!"ADMIN".equals(userRole)) {
            if (!hecho.getIdUsuario().equals(authenticatedUserId)) {
                throw new ForbiddenException("Solo se pueden borrar hechos propios");
            }
        }

        hecho.setEliminado(true);
        hechosRepository.save(hecho);
    }




        @Override
        public List<HechoOutputDTO> devolverHechos(){
            // Buscar hechos validados y no procesados
            List<Hecho> hechosNoProcesados = hechosRepository.buscarATodos().stream()
                    .filter(h -> h.getProcesado() == null || !h.getProcesado())
                    .toList();

            System.out.println(">>> CANTIDAD DE HECHOS NO PROCESADOS: " + hechosNoProcesados.size());

            // Marcar como procesados
            hechosNoProcesados.forEach(h -> {
                h.setProcesado(true);
                hechosRepository.save(h);
            });

            return hechosNoProcesados.stream().map(this::hechoToDTO).toList();
        }


        @Override
        public List<HechoOutputDTO> devolverHechosEditables(Long idUsuario){
            return hechosRepository.buscarHechosEditablesPorUsuario(idUsuario).stream().map(this::hechoToDTO).toList();
        }

        @Override
        public List<HechoOutputDTO> obtenerHechosDelUsuario(Long idUsuario) {
            return hechosRepository.buscarPorUsuario(idUsuario).stream().map(this::hechoToDTO).toList();
        }

        @Override
        public HechoOutputDTO obtenerHechoPorId(Long id) {
            Hecho hecho = hechosRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Hecho no encontrado"));
            return hechoToDTO(hecho);
        }




}