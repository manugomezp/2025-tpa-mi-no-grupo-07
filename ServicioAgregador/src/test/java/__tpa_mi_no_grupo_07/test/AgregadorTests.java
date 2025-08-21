package __tpa_mi_no_grupo_07.test;

import org.Agregador.Application;
import org.Agregador.controllers.DinamicaController;
import org.Agregador.controllers.EstaticaController;
import org.Agregador.helpers.NormalizadorStrings;
import org.Agregador.models.dtos.input.HechoEstaticoDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IFuenteRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.models.repository.impl.CategoriaRepository;
import org.Agregador.models.repository.impl.ColeccionesRepository;
import org.Agregador.models.repository.impl.FuenteRepository;
import org.Agregador.models.repository.impl.HechoRepository;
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
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)

public class AgregadorTests {
//    IColeccionesRepository coleccionesRepository = new ColeccionesRepository();
//    ICategoriaRepository categoriaRepository = new CategoriaRepository();
//    NormalizadorStrings normalizador = new NormalizadorStrings();
//    IHechoRepository hechoRepository = new HechoRepository();
//    IFuenteRepository fuenteRepository = new FuenteRepository();

    //WebClient.Builder webClientBuilder;

//    AgregadorService agregador = new AgregadorService( hechoRepository, coleccionesRepository, webClientBuilder,
//            categoriaRepository,  normalizador, fuenteRepository);


 //   IAServiceEstatica serviceEstatica;
    @Autowired
    EstaticaController estaticaController;
//    AServiceDinamica serviceDinamica = new AServiceDinamica(webClientBuilder);
//    DinamicaController dinamicaController = new DinamicaController(serviceDinamica);


    @Test
    void pedirHechosEstatica(){
        List<HechoEstaticoDTO> hechosDTO = estaticaController.pedirHechos().block();
        assertNotNull(hechosDTO);

        HechoEstaticoDTO unDto = hechosDTO.stream().filter(dto -> dto.getId() == Integer.toUnsignedLong(1)).findFirst().orElse(null);
        assertNotNull(unDto);
        assertEquals(1, unDto.getId());
    }

//    @Test
//    void pedirHechosDinamica(){
//        List<HechoInputDTO> hechosDTO = dinamicaController.pedirHechos().block();
//        assertNotNull(hechosDTO);
//
//        HechoInputDTO unDto = hechosDTO.stream().filter(dto -> Long.parseLong(dto.getIdExterno()) == Integer.toUnsignedLong(1)).findFirst().orElse(null);
//        assertNotNull(unDto);
//        assertEquals(1, Long.parseLong(unDto.getIdExterno()));
//    }



}
