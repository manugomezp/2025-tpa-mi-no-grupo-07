package __tpa_mi_no_grupo_07.services.impl;

import __tpa_mi_no_grupo_07.models.dtos.input.ColeccionInputDTO;
import __tpa_mi_no_grupo_07.models.entities.Coleccion.Coleccion;
import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import __tpa_mi_no_grupo_07.models.repository.IColeccionesRepository;
import __tpa_mi_no_grupo_07.models.repository.ICriterioDePertenenciaRepository;
import __tpa_mi_no_grupo_07.services.IColeccionService;

import java.util.List;

import org.springframework.stereotype.Component;



@Component
public class ColeccionService implements IColeccionService {
    private IColeccionesRepository coleccionesRepository;
    private ICriterioDePertenenciaRepository criterioDePertenenciaRepository;
    @Override
    public void crearColeccion(ColeccionInputDTO coleccionInputDTO){
        coleccionesRepository.guardar(dtoToColeccion(coleccionInputDTO));
    }

    private Coleccion dtoToColeccion(ColeccionInputDTO coleccionInputDTO) {
        String titulo = coleccionInputDTO.getTitulo();
        String descrip = coleccionInputDTO.getDescripcion();
        List<Integer> hechosId = coleccionInputDTO.getHechosId();
        Integer criterioId = coleccionInputDTO.getCriterioDePertenenciaId();
        CriterioDePertenencia criterio = criterioDePertenenciaRepository.buscarID(criterioId);
        // TODO implementación criterioDePertenenciaRepository

        Coleccion coleccion = new Coleccion(titulo, descrip, hechosId, null/*criterioDePertenencia*/);
        return coleccion;
    }
}
