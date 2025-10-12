package org.ServicioDinamico.services;

import org.ServicioDinamico.models.dtos.input.CreacionHechoInputDTO;
import org.ServicioDinamico.models.dtos.input.EdicionHechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;

import java.util.List;


public interface IHechoService {

    void crearHecho(CreacionHechoInputDTO creacionHechoInputDTO);
    void editarHecho(EdicionHechoInputDTO edicionHechoInputDTO);
    void aprobarHecho(long id);
    //void editarHecho(HechoInputDTO hechoInputDTO, Usuario usuario); TODO
    List<HechoOutputDTO> devolverHechos();
    List<HechoOutputDTO> obtenerHechosPendientesDeValidacion();
    void eliminarHecho(Long hecho_id);
    List<HechoOutputDTO> devolverHechosEditables(Long idUsuario);

}


