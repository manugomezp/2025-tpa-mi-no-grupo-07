package __tpa_mi_no_grupo_07.test;

import org.Agregador.Application;
import org.Agregador.controllers.AgregadorControllerPublico;
import org.Agregador.models.dtos.output.HechoOutputDTO;
import org.Agregador.models.entities.Coleccion.ContenidoMultimedia;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.Ubicacion;
import org.Agregador.models.repository.IHechoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

@SpringBootTest(classes = Application.class)
public class AgregadorPublicoHechosTests {
    @Autowired
    AgregadorControllerPublico agregadorControllerPublico;
    @Autowired
    IHechoRepository hechoRepository;

    @Test
    void obtenerHechosConParams(){

        Hecho hechoUno = new Hecho(Long.parseLong("111"),"-", "--", mock(), mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class));
        Hecho hechoDos = new Hecho(Long.parseLong("222"),"-", "--", mock(), mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class));
        Hecho hechoTres = new Hecho(Long.parseLong("333"),"-", "--", mock(), mock(Ubicacion.class), mock(LocalDateTime.class), mock(LocalDateTime.class),  mock(LocalDateTime.class));
        hechoRepository.guardar(List.of(hechoUno,hechoDos,hechoTres));
        Long idHechoUno = hechoUno.getId();

        List<HechoOutputDTO> hechosDTO = agregadorControllerPublico.obtenerHechosConParam(null, null, null, null, null,null ,null);

        assertFalse(hechosDTO.isEmpty());
        assertTrue(hechosDTO.stream().anyMatch(dto -> dto.getIdInterno().equals(idHechoUno)));
        System.out.print("CANTIDAD DE HECHOS "+ hechosDTO.size());
        assertTrue(hechosDTO.size() > 10);

    }

}
