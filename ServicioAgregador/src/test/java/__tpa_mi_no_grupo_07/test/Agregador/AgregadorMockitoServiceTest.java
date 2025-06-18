package __tpa_mi_no_grupo_07.test.Agregador;

import org.Agregador.models.dtos.input.DinamicoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.EstaticoJsonHechosResponseDTO;
import org.Agregador.models.dtos.input.HechoInputDTO;
import org.Agregador.models.entities.Coleccion.Categoria;
import org.Agregador.models.entities.Coleccion.Coleccion;
import org.Agregador.models.entities.Coleccion.Hecho;
import org.Agregador.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import org.Agregador.models.repository.ICategoriaRepository;
import org.Agregador.models.repository.IColeccionesRepository;
import org.Agregador.models.repository.IHechoRepository;
import org.Agregador.services.IAServiceEstatica;
import org.Agregador.services.impl.AServiceDinamica;
import org.Agregador.services.impl.AServiceEstatica;
import org.Agregador.services.impl.AgregadorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;

public class AgregadorMockitoServiceTest {

    @Mock
    private IHechoRepository hechoRepository;

    @Mock
    private IColeccionesRepository coleccionesRepository;

    @Mock
    private ICategoriaRepository categoriaRepository;

    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private WebClient estaticaWebClient;

    @Mock
    private WebClient dinamicaWebClient;

    private AgregadorService agregadorService;
    private AServiceDinamica aServiceDinamica;
    private AServiceEstatica aServiceEstatica;

    @SuppressWarnings({"unchecked", "rawtypes"})
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        when(webClientBuilder.baseUrl(anyString())).thenReturn(webClientBuilder);
        when(webClientBuilder.build()).thenReturn(estaticaWebClient, dinamicaWebClient);

        agregadorService = new AgregadorService();
        aServiceDinamica = new AServiceDinamica(webClientBuilder);
        aServiceEstatica = new AServiceEstatica(webClientBuilder);

        agregadorService.hechoRepository = hechoRepository;
        agregadorService.coleccionesRepository = coleccionesRepository;
        agregadorService.categoriaRepository = categoriaRepository;

        // Mocks para estaticaWebClient
        WebClient.RequestHeadersUriSpec estaticaUriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec estaticaHeadersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec estaticaResponseSpec = mock(WebClient.ResponseSpec.class);

        when((WebClient.RequestHeadersUriSpec) estaticaWebClient.get()).thenReturn(estaticaUriSpec);
        when(estaticaUriSpec.uri(anyString())).thenReturn(estaticaHeadersSpec);
        when(estaticaHeadersSpec.retrieve()).thenReturn(estaticaResponseSpec);

        List<HechoInputDTO> hechosFalsos = List.of(
                new HechoInputDTO("Título", "Desc", 1L, 10.0, 20.0, LocalDateTime.now())
        );
        when(estaticaResponseSpec.bodyToMono(EstaticoJsonHechosResponseDTO.class))
                .thenReturn(Mono.just(new EstaticoJsonHechosResponseDTO(hechosFalsos)));

        // Mocks para dinamicaWebClient
        WebClient.RequestHeadersUriSpec dinamicaUriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec dinamicaHeadersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec dinamicaResponseSpec = mock(WebClient.ResponseSpec.class);

        when((WebClient.RequestHeadersUriSpec) dinamicaWebClient.get()).thenReturn(dinamicaUriSpec);
        when(dinamicaUriSpec.uri(anyString())).thenReturn(dinamicaHeadersSpec);
        when(dinamicaHeadersSpec.retrieve()).thenReturn(dinamicaResponseSpec);

        when(dinamicaResponseSpec.bodyToMono(DinamicoJsonHechosResponseDTO.class))
                .thenReturn(Mono.just(new DinamicoJsonHechosResponseDTO(hechosFalsos)));

        Categoria categoria = new Categoria("test");
        when(categoriaRepository.buscarID(anyLong())).thenReturn(categoria);

        Coleccion coleccion = new Coleccion("Colección Test", "Descripcion jijo");

        // Mock para criterioDePertenencia que devuelve la misma lista que recibe (no null)
        CriterioDePertenencia criterioMock = mock(CriterioDePertenencia.class);
        when(criterioMock.cumpleCriterio(anyList())).thenAnswer(invocation -> invocation.getArgument(0));

        coleccion.setCriterioDePertenencia(criterioMock);

        when(coleccionesRepository.buscarATodos()).thenReturn(List.of(coleccion));
    }

    @Test
    public void testRefrescarColecciones() {
        agregadorService.refrescarColecciones();
        verify(hechoRepository, atLeastOnce()).guardar(anyList());
    }
}
