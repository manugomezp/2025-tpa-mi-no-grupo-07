package __tpa_mi_no_grupo_07.test;

import org.Agregador.Application;
import org.Agregador.controllers.DinamicaController;
import org.Agregador.controllers.EstaticaController;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.HechoDinamicoDTO;
import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.impl.CategoriaRepository;
import org.Agregador.models.repository.impl.ColeccionesRepository;
import org.Agregador.models.repository.impl.FuenteRepository;
import org.Agregador.models.repository.impl.HechoRepository;
import org.Agregador.services.IAServiceDinamica;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.Agregador.services.impl.AgregadorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.reactive.function.client.WebClient;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@SpringBootTest(classes = Application.class)

public class AgregadorTests {
    @Autowired
    IColeccionesRepository coleccionesRepository = new ColeccionesRepository();
    @Autowired
    ICategoriaRepository categoriaRepository = new CategoriaRepository();
    @Autowired
    NormalizadorStrings normalizador = new NormalizadorStrings();
    @Autowired
    IHechoRepository hechoRepository = new HechoRepository();
    @Autowired
    IFuenteRepository fuenteRepository = new FuenteRepository();
    @Autowired
    IAServiceEstatica serviceEstatica;
    @Autowired
    IAServiceDinamica serviceDinamica;
    @Autowired
    AgregadorService agregador = new AgregadorService( hechoRepository, coleccionesRepository, serviceEstatica, serviceDinamica,
            categoriaRepository,  normalizador, fuenteRepository);
    @Autowired
    EstaticaController estaticaController;
    @Autowired
    DinamicaController dinamicaController;


    @Test
    void pedirHechosEstatica(){
        List<HechoEstaticoDTO> hechosDTO = estaticaController.pedirHechos().block();
        assertNotNull(hechosDTO);

        HechoEstaticoDTO unDto = hechosDTO.stream().filter(dto -> dto.getId() == Integer.toUnsignedLong(1)).findFirst().orElse(null);
        assertNotNull(unDto);
        assertEquals(1, unDto.getId());
    }

    @Test
    void pedirHechosDinamica(){
        List<HechoDinamicoDTO> hechosDTO = dinamicaController.pedirHechos().block();
        assertNotNull(hechosDTO);

        HechoDinamicoDTO unDto = hechosDTO.stream().filter(dto -> dto.getId() == Integer.toUnsignedLong(1)).findFirst().orElse(null);
        assertNotNull(unDto);
        assertEquals(1, unDto.getId());
    }

    @Test
    void refrescarColecciones(){
        agregador.refrescarColecciones().block();
        List<Hecho> hechos = hechoRepository.buscarATodos();
       // System.out.println("Repo en Test: " + hechoRepository.hashCode());
        for(Hecho hecho : hechos){
            System.out.println("Id del Hecho: " + hecho.getId());
        }

        assertFalse(hechos.isEmpty());
        assertTrue(hechos.size() > 10);
    }



}
