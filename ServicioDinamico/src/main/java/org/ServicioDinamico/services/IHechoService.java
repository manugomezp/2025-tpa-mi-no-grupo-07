package org.ServicioDinamico.services;

import org.ServicioDinamico.models.dtos.input.CreacionHechoInputDTO;
import org.ServicioDinamico.models.dtos.input.EdicionHechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;

import java.util.List;


public interface IHechoService {

    void crearHecho(CreacionHechoInputDTO creacionHechoInputDTO, Long authenticatedUserId);
    void editarHecho(EdicionHechoInputDTO edicionHechoInputDTO, Long authenticatedUserId, String userRole);
    void aprobarHecho(long id);
    List<HechoOutputDTO> devolverHechos();
    List<HechoOutputDTO> obtenerHechosPendientesDeValidacion();
    void eliminarHecho(Long hecho_id, Long authenticatedUserId, String userRole);
    List<HechoOutputDTO> devolverHechosEditables(Long idUsuario);
    List<HechoOutputDTO> obtenerHechosDelUsuario(Long idUsuario);
    HechoOutputDTO obtenerHechoPorId(Long id);
}


