package org.ServicioDinamico.services;

import org.ServicioDinamico.models.dtos.input.HechoInputDTO;
import org.ServicioDinamico.models.dtos.output.HechoOutputDTO;
import org.ServicioDinamico.models.entities.Hechos.Hecho;
import org.ServicioDinamico.models.entities.Usuario.Usuario;
import org.ServicioDinamico.models.repository.IHechoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface IHechoService {

    void subirHecho(HechoInputDTO hechoInputDTO);
    void editarHecho(HechoInputDTO hechoInputDTO);
    //void editarHecho(HechoInputDTO hechoInputDTO, Usuario usuario); TODO
    List<HechoOutputDTO> devolverHechos();
    List<HechoOutputDTO> obtenerHechosPendientesDeValidacion();
    void eliminarHecho(Long hecho_id);

}


