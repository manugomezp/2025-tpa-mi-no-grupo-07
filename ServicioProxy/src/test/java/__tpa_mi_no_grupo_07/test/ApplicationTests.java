package __tpa_mi_no_grupo_07.test;

import __tpa_mi_no_grupo_07.models.dtos.input.HechoInputDTO;
import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioCategoria;
import __tpa_mi_no_grupo_07.models.entities.CriteriosPertenencia.CriterioDePertenencia;
import __tpa_mi_no_grupo_07.models.repository.ICategoriaRepository;
import __tpa_mi_no_grupo_07.models.repository.IColeccionesRepository;
import __tpa_mi_no_grupo_07.models.repository.IHechoRepository;
import __tpa_mi_no_grupo_07.services.IAgregadorService;
import __tpa_mi_no_grupo_07.services.impl.HechoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import __tpa_mi_no_grupo_07.models.entities.Fuentes.*;
import __tpa_mi_no_grupo_07.services.impl.FuenteService;
import java.util.concurrent.atomic.AtomicLong;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ApplicationTests {
    
    @Autowired
    private IAgregadorService agregadorService;
    
    @Autowired
    private FuenteService fuenteService;
    
    @Autowired
    private IHechoRepository hechoRepository;
    
    @Autowired
    private IColeccionesRepository coleccionesRepository;
    
    @Test
    void contextLoads() {
        assertNotNull(agregadorService);
        assertNotNull(fuenteService);
        assertNotNull(hechoRepository);
        assertNotNull(coleccionesRepository);
    }
    
    
    @Test
    void testImportarHechosDeFuente() {
        // Crear una fuente de prueba
        Fuente fuente = new Fuente();
        fuente.setTipo(TipoFuente.PROXY);
        fuente.setUrl("https://api-ddsi.disilab.ar/public");
        
        List<Hecho> hechos = fuenteService.importarHechosDeFuente(fuente);
        assertNotNull(hechos);
    }
    
    @Test
    void testBuscarHechoPorID() {
        // Primero creamos un hecho
        HechoInputDTO hechoInput = new HechoInputDTO();
        hechoInput.setTitulo("Test Hecho ID");
        hechoInput.setDescripcion("Descripción de prueba para ID");
        hechoInput.setFechaDelHecho(LocalDateTime.now());
        
        agregadorService.subirHecho(hechoInput);
        
        // Buscamos el hecho por ID
        HechoOutputDTO hecho = agregadorService.buscarHechoPorID(1L);
        assertNotNull(hecho);
        assertEquals("Test Hecho ID", hecho.getTitulo());
    }

}
