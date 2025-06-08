package __tpa_mi_no_grupo_07.services;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


public interface IHechoService {

    //private IHechoRepository hechoRepository;

    //HechoOutputDTO subirHecho(HechoInputDTO hechoInputDTO);

    void subirHecho(HechoInputDTO hechoInputDTO);

}