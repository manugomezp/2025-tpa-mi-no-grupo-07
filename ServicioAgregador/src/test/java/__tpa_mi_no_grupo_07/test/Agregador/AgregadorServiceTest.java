package __tpa_mi_no_grupo_07.test.Agregador;


import org.Agregador.config.WebClientConfig;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.entities.Coleccion.Fuente;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.Coleccion.TipoFuente;
import org.Agregador.models.entities.Coleccion.TipoOrigen;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.impl.AgregadorService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = {AgregadorService.class, WebClientConfig.class})
public class AgregadorServiceTest {

    @Autowired
    private AgregadorService agregadorService;

    @MockBean
    private IHechoRepository hechoRepository;

    @MockBean
    private ICategoriaRepository categoriaRepository;

    @MockBean
    private IColeccionesRepository coleccionesRepository;

    @Test
    public void testCrearHechoAPartirDeFuenteDinamica() {
        // Simula entrada desde servicio dinámico
        HechoInputDTO hechoInput = new HechoInputDTO();
        hechoInput.setTitulo("Simulado");
        hechoInput.setDescripcion("Hecho desde test");
        hechoInput.setCategoriaId(1L);
        hechoInput.setLatitud(-34.61);
        hechoInput.setLongitud(-58.38);
        hechoInput.setFechaDelHecho(java.time.LocalDateTime.now());
        var fuenteDinamica = new Fuente(TipoFuente.DINAMICA);

        var hecho = agregadorService.InputDTOToHecho(hechoInput, TipoOrigen.CARGA_CONTRIBUYENTE, fuenteDinamica);

        assertFalse(hecho.getEliminado());
        Mockito.verifyNoInteractions(hechoRepository);
    }


}
